package support;

import org.junit.Test;
import static org.junit.Assert.*;

public class JsonHelperTest {

    @Test
    public void testAlterarCampoSimples() {
        String json = "{\"nome\": \"João\", \"idade\": 30}";
        String resultado = JsonHelper.alterarCampo(json, "nome", "Maria");

        assertTrue(resultado.contains("Maria"));
        System.out.println("JSON modificado: " + resultado);
    }

    @Test
    public void testAlterarCampoAninhado() {
        String json = "{\"usuario\": {\"nome\": \"João\", \"email\": \"joao@test.com\"}}";
        String resultado = JsonHelper.alterarCampo(json, "usuario.email", "novo@test.com");

        assertTrue(resultado.contains("novo@test.com"));
        System.out.println("JSON modificado: " + resultado);
    }

    @Test
    public void testAlterarCampoNumerico() {
        String json = "{\"valor\": 10.50}";
        String resultado = JsonHelper.alterarCampo(json, "valor", "25.75");

        assertTrue(resultado.contains("25.75"));
        System.out.println("JSON modificado: " + resultado);
    }
}