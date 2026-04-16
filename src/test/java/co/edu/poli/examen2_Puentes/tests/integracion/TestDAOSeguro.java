package co.edu.poli.examen2_Puentes.tests.integracion;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import co.edu.poli.examen2_Puentes.modelo.*;
import co.edu.poli.examen2_Puentes.servicios.DAOSeguro;

public class TestDAOSeguro {

    DAOSeguro dao = new DAOSeguro();

    @Test
    void create_seguroVehiculo_y_readone() throws Exception {

        Asegurado asegurado = new Asegurado("A001", "Test");

        SeguroVehiculo vehiculo = new SeguroVehiculo(
                "999001",
                "2025-12-25",
                true,
                asegurado,
                "Toyota"
        );

        String result = dao.create(vehiculo);

        assertTrue(result.contains("guardado"));

        Seguro s = dao.readone("999001");

        assertNotNull(s);
        assertTrue(s instanceof SeguroVehiculo);

        SeguroVehiculo v = (SeguroVehiculo) s;
        assertEquals("Toyota", v.getMarca());
    }

    @Test
    void create_seguroVida_y_readone() throws Exception {

        Asegurado asegurado = new Asegurado("A001", "Test");

        SeguroVida vida = new SeguroVida(
                "999002",
                "2025-12-25",
                true,
                asegurado,
                "Juan Perez"
        );

        String result = dao.create(vida);

        assertTrue(result.contains("guardado"));

        Seguro s = dao.readone("999002");

        assertNotNull(s);
        assertTrue(s instanceof SeguroVida);

        SeguroVida v = (SeguroVida) s;
        assertEquals("Juan Perez", v.getBeneficiario());
    }

    @Test
    void readone_noExiste() throws Exception {

        Seguro s = dao.readone("000000");

        assertNull(s);
    }
}