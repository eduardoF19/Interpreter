package padroescomportamentais.interpreter;

public class Divisao implements Interpretador {

    private double a;
    private double b;

    public Divisao(ValorNumerico a, ValorNumerico b) {
        this.a = a.getValor();
        this.b = b.getValor();
    }

    @Override
    public double interpretar() {
        return a / b;
    }
}