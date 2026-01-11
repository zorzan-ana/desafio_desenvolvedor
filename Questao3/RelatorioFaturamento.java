package Questao3;

import java.util.Random;

public class RelatorioFaturamento {

    public static void main(String[] args) {
        double[] faturamentoPorDia = new double[365];

        preencherFaturamentoAnual(faturamentoPorDia);
        gerarRelatorioAnual(faturamentoPorDia);
    }

    private static void gerarRelatorioAnual(double[] faturamentoPorDia) {
        double menorFaturamento = Double.MAX_VALUE;
        double maiorFaturamento = Double.MIN_VALUE;
        double faturamentoTotal = 0;
        int quantidadeDiasComFaturamento = 0;

        for (double faturamentoDoDia : faturamentoPorDia) {
            if (faturamentoDoDia > 0) {
                if (faturamentoDoDia < menorFaturamento) {
                    menorFaturamento = faturamentoDoDia;
                }
                if (faturamentoDoDia > maiorFaturamento) {
                    maiorFaturamento = faturamentoDoDia;
                }
                faturamentoTotal += faturamentoDoDia;
                quantidadeDiasComFaturamento++;
            }
        }

        double mediaDiaria = quantidadeDiasComFaturamento > 0
                ? faturamentoTotal / quantidadeDiasComFaturamento
                : 0;

        int quantidadeDiasAcimaDaMedia = contarDiasAcimaDaMedia(
                faturamentoPorDia,
                mediaDiaria
        );

        exibirRelatorio(
                menorFaturamento,
                maiorFaturamento,
                mediaDiaria,
                quantidadeDiasComFaturamento,
                quantidadeDiasAcimaDaMedia
        );
    }

    private static int contarDiasAcimaDaMedia(double[] faturamentoPorDia, double mediaDiaria) {
        int contador = 0;

        for (double faturamentoDoDia : faturamentoPorDia) {
            if (faturamentoDoDia > mediaDiaria) {
                contador++;
            }
        }

        return contador;
    }

    private static void exibirRelatorio(
            double menorFaturamento,
            double maiorFaturamento,
            double mediaDiaria,
            int quantidadeDiasComFaturamento,
            int quantidadeDiasAcimaDaMedia
    ) {
        System.out.println("======= RELATÓRIO ANUAL =======");
        System.out.printf("Menor faturamento do ano:  R$ %.2f%n", menorFaturamento);
        System.out.printf("Maior faturamento do ano:  R$ %.2f%n", maiorFaturamento);
        System.out.printf(
                "Média diária (considerando %d dias): R$ %.2f%n",
                quantidadeDiasComFaturamento,
                mediaDiaria
        );
        System.out.println("Dias com faturamento acima da média: " + quantidadeDiasAcimaDaMedia);
    }

    private static void preencherFaturamentoAnual(double[] faturamentoPorDia) {
        Random random = new Random();

        for (int dia = 0; dia < 61; dia++) {
            faturamentoPorDia[dia] = 0.0;
        }

        for (int dia = 61; dia < 365; dia++) {
            faturamentoPorDia[dia] = 1000.0 + random.nextDouble() * 4000.0;
        }

        for (int i = 0; i < faturamentoPorDia.length; i++) {
            int indiceAleatorio = random.nextInt(faturamentoPorDia.length);
            double valorTemporario = faturamentoPorDia[i];
            faturamentoPorDia[i] = faturamentoPorDia[indiceAleatorio];
            faturamentoPorDia[indiceAleatorio] = valorTemporario;
        }
    }
}
