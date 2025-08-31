package br.com.toysystem.util;

import br.com.toysystem.util.Validador;
import org.junit.Test;
import static org.junit.Assert.*;

public class ValidadorTest {

    @Test
    public void testCpfValidoComOnzeDigitos() {
        assertTrue(Validador.cpfValido("12345678901"));
    }

    @Test
    public void testCpfInvalidoComMenosDigitos() {
        assertFalse(Validador.cpfValido("12345"));
    }

    @Test
    public void testCpfInvalidoComLetras() {
        assertFalse(Validador.cpfValido("12345abcde1"));
    }
}
