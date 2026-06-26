/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package consultaagendada;
import java.util.Scanner;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    static Scanner scanner = new Scanner(System.in);

    public Data() {
    }

    public Data(int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public void setData(int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public void setData() {
        System.out.print("Digite o dia: ");
        this.dia = scanner.nextInt();
        System.out.print("Digite o mes: ");
        this.mes = scanner.nextInt();
        System.out.print("Digite o ano: ");
        this.ano = scanner.nextInt();
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getData() {
        return String.format("%02d/%02d/%02d", dia, mes, ano % 100);
    }
}
