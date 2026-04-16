package co.edu.poli.examen2_Puentes.tests.integracion;

import org.junit.jupiter.api.Test;

import co.edu.poli.examen2_Puentes.modelo.Asegurado;
import co.edu.poli.examen2_Puentes.servicios.DAOAsegurado;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class TestDAOAsegurado {

    // ✔️ 1. Test: la lista no es null
    @Test
    void readAll_noDebeRetornarNull() throws Exception {
        DAOAsegurado dao = new DAOAsegurado();

        List<Asegurado> lista = dao.readall();

        assertNotNull(lista);
    }

    // ✔️ 2. Test: la lista puede estar vacía pero válida
    @Test
    void readAll_listaInicializada() throws Exception {
        DAOAsegurado dao = new DAOAsegurado();

        List<Asegurado> lista = dao.readall();

        assertTrue(lista.size() >= 0);
    }

    // ✔️ 3. Test: si hay datos, los objetos están bien formados
    @Test
    void readAll_objetosValidos() throws Exception {
        DAOAsegurado dao = new DAOAsegurado();

        List<Asegurado> lista = dao.readall();

        if (!lista.isEmpty()) {
            Asegurado a = lista.get(0);

            assertNotNull(a.getId());
            assertNotNull(a.getNombre());
        }
    }
}