package padroescomportamentais.interpreter;

public class ValorNumerico implements Interpretador {

    private double valor;

    public ValorNumerico(double valor) {
        this.valor = valor;
    }

    @Override
    public double interpretar() {
        return valor;
    }

    public double getValor() {
        return valor;
    }
}