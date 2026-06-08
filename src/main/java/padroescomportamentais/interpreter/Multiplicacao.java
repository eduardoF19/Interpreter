package padroescomportamentais.interpreter;

public class Multiplicacao implements Interpretador {

    private double a;
    private double b;

    public Multiplicacao(ValorNumerico a, ValorNumerico b) {
        this.a = a.getValor();
        this.b = b.getValor();
    }

    @Override
    public double interpretar() {
        return a * b;
    }
}