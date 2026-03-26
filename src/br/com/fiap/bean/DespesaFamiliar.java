// João Arthur Maia Almeida RM 573458
// Lucas José RM 565561
// Guilherme Ribeiro Matias RM 573890
package br.com.fiap.bean;

public class DespesaFamiliar {
    //atributos
    public double rendaFamiliar;
    public int numeroDeMoradores;
    public double gastoComLuz;
    public double gastoComAgua;
    public double gastoComInternet;
    public double valorMensalidadeDaAcademia;

    //métodos
    public double calcularTotalDeDespesas(){
        double despesasTotais;
        //calculo do gasto da academia
        double gastoAcademia = numeroDeMoradores * valorMensalidadeDaAcademia;
        //calculo despesas totais
        despesasTotais = gastoComLuz + gastoComAgua + gastoComInternet + gastoAcademia;
        return despesasTotais;


    }
    public double calcularRendaFamiliarLiquida(){
        double rendaFamiliarLiquida;
        rendaFamiliarLiquida = rendaFamiliar - calcularTotalDeDespesas();
        return rendaFamiliarLiquida;
    }



}
