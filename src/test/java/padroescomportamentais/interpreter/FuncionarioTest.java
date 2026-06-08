package padroescomportamentais.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FuncionarioTest {

    @Test
    void deveCalcularSalario() {

        Funcionario funcionario =
                new Funcionario();

        funcionario.setHorasTrabalhadas(160);
        funcionario.setBonus(500);

        assertEquals(
                5300,
                funcionario.calcularSalario(),
                0.01
        );
    }
}