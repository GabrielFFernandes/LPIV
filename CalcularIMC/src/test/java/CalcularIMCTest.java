
import org.example.CalcularIMC;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CalcularIMCTest  {



    @Test
    public void testMulherAbaixoPeso() {
        assertEquals("abaixo do peso", CalcularIMC.calcularIMC(50, 1.65, 'F'));
    }

    @Test
    public void testMulherPesoNormal() {
        assertEquals("Peso normal", CalcularIMC.calcularIMC(60, 1.65, 'F'));
    }

    @Test
    public void testMulherObesa() {
        assertEquals("Obeso", CalcularIMC.calcularIMC(95, 1.60, 'F'));
    }

    @Test
    public void testHomemAbaixoPeso() {
        assertEquals("abaixo do peso", CalcularIMC.calcularIMC(60, 1.80, 'M'));
    }

    @Test
    public void testHomemPesoNormal() {
        assertEquals("Peso normal", CalcularIMC.calcularIMC(75, 1.80, 'M'));
    }

    @Test
    public void testHomemObeso() {
        assertEquals("Obeso", CalcularIMC.calcularIMC(120, 1.75, 'M'));
    }

    @Test
    public void testSexoInvalido() {
        assertEquals("Sexo inválido", CalcularIMC.calcularIMC(70, 1.70, 'X'));
    }
}
