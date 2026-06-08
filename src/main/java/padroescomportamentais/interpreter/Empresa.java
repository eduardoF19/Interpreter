package padroescomportamentais.interpreter;

public class Empresa {

    private static final String FORMULA =
            "horas * 30 + bonus";

    public static double calcularSalario(
            double horas,
            double bonus
    ) {

        String expressao = FORMULA;

        expressao = expressao.replace(
                "horas",
                Double.toString(horas)
        );

        expressao = expressao.replace(
                "bonus",
                Double.toString(bonus)
        );

        return new InterpretadorFormula(
                expressao
        ).interpretar();
    }
}