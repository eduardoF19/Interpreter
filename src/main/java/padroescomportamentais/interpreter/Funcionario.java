package padroescomportamentais.interpreter;

public class Funcionario {

    private double horasTrabalhadas;
    private double bonus;

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double calcularSalario() {

        return Empresa.calcularSalario(
                horasTrabalhadas,
                bonus
        );
    }
}