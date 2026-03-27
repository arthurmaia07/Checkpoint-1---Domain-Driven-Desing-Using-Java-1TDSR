// João Arthur Maia Almeida RM 573458
// Lucas José Paolillo Vasconcelos RM 565561
// Thiago Dias Gomes RM 569675
package br.com.fiap.main;
import br.com.fiap.bean.DespesaFamiliar;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        DespesaFamiliar despesa = new DespesaFamiliar();

        Scanner scanner;
        try {
            scanner = new Scanner(System.in);

            System.out.printf("digite a renda familiar: ");
            despesa.rendaFamiliar = scanner.nextDouble();

            System.out.printf("digite o numero de moradores: ");
            despesa.numeroDeMoradores = scanner.nextInt();

            System.out.printf("digite o valor da conta de agua: ");
            despesa.gastoComAgua = scanner.nextDouble();

            System.out.printf("digite o valor da conta de luz: ");
            despesa.gastoComLuz = scanner.nextDouble();

            System.out.printf("digite o valor da conta de internet: ");
            despesa.gastoComInternet = scanner.nextDouble();

            System.out.printf("digite o valor da mensalidade da academia: ");
            despesa.valorMensalidadeDaAcademia = scanner.nextDouble();

            despesa.calcularTotalDeDespesas();
            despesa.calcularRendaFamiliarLiquida();

            System.out.printf("Renda familiar: R$ %.3f\nDespesas totais: R$ %.3f\nRenda liquida: R$ %.3f", despesa.rendaFamiliar, despesa.calcularTotalDeDespesas(), despesa.calcularRendaFamiliarLiquida());

            scanner.close();
        }
        catch (Exception e) {
            System.out.println("Algum valor ou o número de moradores foi digitado incorretamente.");

        }
    }
}
