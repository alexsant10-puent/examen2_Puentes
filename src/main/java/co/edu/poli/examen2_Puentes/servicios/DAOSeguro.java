package co.edu.poli.examen2_Puentes.servicios;

import co.edu.poli.examen2_Puentes.modelo.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class DAOSeguro implements CRUD<Seguro> {

    @Override
    public String create(Seguro s) throws Exception {

        Connection con = ConexionBD.getInstancia().getConexion();
        con.setAutoCommit(false);

        String SQL_INSERT_SEGURO = "INSERT INTO seguro (numero, fecha_exp, estado, asegurado_id) VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(SQL_INSERT_SEGURO);
        ps.setString(1, s.getNumero());
        ps.setString(2, s.getFechaExpedicion());
        ps.setBoolean(3, s.isEstado());
        ps.setString(4, s.getAsegurado().getId());
        ps.executeUpdate();

        String SQL_INSERT_VEHICULO = "INSERT INTO seguro_vehiculo (numero, marca) VALUES (?, ?)";
        String SQL_INSERT_VIDA = "INSERT INTO seguro_vida (numero, beneficiario) VALUES (?, ?)";

        String sql = (s instanceof SeguroVehiculo) ? SQL_INSERT_VEHICULO : SQL_INSERT_VIDA;

        ps = con.prepareStatement(sql);
        ps.setString(1, s.getNumero());

        if (s instanceof SeguroVehiculo)
            ps.setString(2, ((SeguroVehiculo) s).getMarca());
        else
            ps.setString(2, ((SeguroVida) s).getBeneficiario());

        try {
            ps.executeUpdate();
            con.commit();
            return "✔ Seguro [" + s.getNumero() + "] guardado correctamente.";
        } catch (Exception e) {
            con.rollback();
            return e.getMessage();
        } finally {
            con.setAutoCommit(true);
        }
    }

    @Override
    public <K> Seguro readone(K num) throws Exception {

        Connection con = ConexionBD.getInstancia().getConexion();

        // 🔹 VEHICULO
        String SQL_SELECT_VEHICULO =
                "SELECT s.numero, s.fecha_exp, s.estado, " +
                "a.id AS asegurado_id, a.nombre AS asegurado_nombre, " +
                "v.marca " +
                "FROM seguro_vehiculo v " +
                "INNER JOIN seguro s ON v.numero = s.numero " +
                "INNER JOIN asegurado a ON s.asegurado_id = a.id " +
                "WHERE v.numero = ?";

        PreparedStatement ps = con.prepareStatement(SQL_SELECT_VEHICULO);
        ps.setString(1, (String) num);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new SeguroVehiculo(
                    rs.getString("numero"),
                    rs.getString("fecha_exp"),
                    rs.getBoolean("estado"),
                    new Asegurado(
                            rs.getString("asegurado_id"),
                            rs.getString("asegurado_nombre")
                    ),
                    rs.getString("marca")
            );
        }

        // 🔹 VIDA
        String SQL_SELECT_VIDA =
                "SELECT s.numero, s.fecha_exp, s.estado, " +
                "a.id AS asegurado_id, a.nombre AS asegurado_nombre, " +
                "v.beneficiario " +
                "FROM seguro_vida v " +
                "INNER JOIN seguro s ON v.numero = s.numero " +
                "INNER JOIN asegurado a ON s.asegurado_id = a.id " +
                "WHERE v.numero = ?";

        ps = con.prepareStatement(SQL_SELECT_VIDA);
        ps.setString(1, (String) num);
        rs = ps.executeQuery();

        if (rs.next()) {
            return new SeguroVida(
                    rs.getString("numero"),
                    rs.getString("fecha_exp"),
                    rs.getBoolean("estado"),
                    new Asegurado(
                            rs.getString("asegurado_id"),
                            rs.getString("asegurado_nombre")
                    ),
                    rs.getString("beneficiario")
            );
        }

        return null;
    }

    @Override
    public List<Seguro> readall() {
        return null;
    }
}