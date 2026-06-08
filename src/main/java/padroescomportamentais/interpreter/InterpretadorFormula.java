package padroescomportamentais.interpreter;

import java.util.Stack;

public class InterpretadorFormula implements Interpretador {

    private Interpretador interpretadorFinal;

    public InterpretadorFormula(String expressao) {

        Stack<ValorNumerico> pilha = new Stack<>();

        String[] elementos = expressao.split(" ");

        for (int i = 0; i < elementos.length; i++) {

            String elemento = elementos[i];

            if (elemento.matches("\\d+(\\.\\d+)?")) {

                pilha.push(
                        new ValorNumerico(
                                Double.parseDouble(elemento)
                        )
                );
            }

            else if (elemento.equals("+")) {

                ValorNumerico esquerda = pilha.pop();
                ValorNumerico direita =
                        new ValorNumerico(
                                Double.parseDouble(elementos[++i])
                        );

                pilha.push(
                        new ValorNumerico(
                                new Soma(esquerda, direita).interpretar()
                        )
                );
            }

            else if (elemento.equals("*")) {

                ValorNumerico esquerda = pilha.pop();
                ValorNumerico direita =
                        new ValorNumerico(
                                Double.parseDouble(elementos[++i])
                        );

                pilha.push(
                        new ValorNumerico(
                                new Multiplicacao(esquerda, direita).interpretar()
                        )
                );
            }
        }

        interpretadorFinal = pilha.pop();
    }

    @Override
    public double interpretar() {
        return interpretadorFinal.interpretar();
    }
}