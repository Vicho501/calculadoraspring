package cl.usm.calculadoraspring.services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraServiceTest {

    @Test
    void calculaSumaOK() {

        CalculadoraService calculadoraService = new CalculadoraService();
        double res = calculadoraService.calcular("+", 1, 2);
        assertEquals( 3, res);
    }

    @Test
    void calcularRestaOk(){
        CalculadoraService calculadoraService=new CalculadoraService();
        double res= calculadoraService.calcular("-", 4, 2);
        assertEquals(2, res);
    }
    @Test
    void  calcularMultiOk(){
        CalculadoraService calculadoraService=new CalculadoraService();
        double res= calculadoraService.calcular("*", 2,2);
        assertEquals(4,res);
    }

    @Test
    void calcualarDivicionOk(){
        CalculadoraService calculadoraService=new CalculadoraService();
        double res= calculadoraService.calcular("/", 4,0);
        assertEquals(0, res*);
    }
}