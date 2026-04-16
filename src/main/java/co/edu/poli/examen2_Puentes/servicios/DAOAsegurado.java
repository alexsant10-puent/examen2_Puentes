package co.edu.poli.examen2_Puentes.servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import co.edu.poli.examen2_Puentes.modelo.Asegurado;

public class DAOAsegurado implements CRUD<Asegurado> {

    @Override
    public String create(Asegurado a) {
        return null;
    }

    @Override
    public <K> Asegurado readone(K id) throws Exception {
        return null;
    }

    @Override
    public List<Asegurado> readall() throws Exception {

        Connection con = ConexionBD.getInstancia().getConexion();
        List<Asegurado> lista = new ArrayList<>();

        String SQL_SELECT_ASEGURADO =
                "SELECT a.id AS asegurado_id, a.nombre AS asegurado_nombre FROM asegurado a;";

        PreparedStatement ps = con.prepareStatement(SQL_SELECT_ASEGURADO);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Asegurado a = new Asegurado(
                    rs.getString("asegurado_id"),
                    rs.getString("asegurado_nombre")
            );
            lista.add(a);
        }

        return lista;
    }
}