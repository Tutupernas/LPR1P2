/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lpr1p2;

// Ex 1 Arhthur Godoy e Emerson Oliveira

import java.text.DateFormat;
import java.util.Date;
import java.util.Scanner;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    private static final int[] DIAS_POR_MES = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    
    
    private static final String[] MESES_EXTENSO = {
        
        "", "Janeiro", "Fevereiro", "Março", 
        "Abril", "Maio", "Junho",
       
        "Julho", "Agosto", "Setembro",
        "Outubro", "Novembro", "Dezembro"
            
    };


    public Data() {
        
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            try {
                System.out.print("Digite o ano: ");
                int a = Integer.parseInt(sc.nextLine());
                if (a > 0) { this.ano = a; break; }
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números.");
            }
        }

        while (true) {
            
            try {
                System.out.print("Digite o mês: ");
                
                
                int m = Integer.parseInt(sc.nextLine());
                if (m >= 1 && m <= 12) { this.mes = m; break; }
                
            } catch (NumberFormatException e) {
                
                System.out.println("Digite apenas números.");
            }
        }

        while (true) {
            try {
                System.out.print("Digite o dia: ");
                int d = Integer.parseInt(sc.nextLine());
                
                if (validarData(d, this.mes, this.ano)) { this.dia = d; break; }
                System.out.println("Dia inválido para este mês/ano. Redigite.");
                
            } catch (NumberFormatException e) {
                
                System.out.println("Digite apenas números.");
            }
        }
    }

    // Construtor parametrizado
    public Data(int dia, int mes, int ano) {
        
        
        if (validarData(dia, mes, ano)) {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        } else {
            this.dia = 1;
            this.mes = 1;
            this.ano = 2000;
        }
    }

    public int getDia() { 
        
        return this.dia; 
    }

    public void setDia(int dia) {
        
        
        if (validarData(dia, this.mes, this.ano)) {
            this.dia = dia;
        }
    }

    public int getMes() { 
        
        return this.mes; 
    }

    public void setMes(int mes) {
        
        if (validarData(this.dia, mes, this.ano)) {
            this.mes = mes;
        }
    }

    public int getAno() { 
        
        return this.ano; 
    }

    public void setAno(int ano) {
        
        
        if (validarData(this.dia, this.mes, ano)) {
            this.ano = ano;
        }
    }

    public void entraDia() {
        
        Scanner sc = new Scanner(System.in);
        
        
        while (true) {
            
            
            try {
                System.out.print("Novo dia: ");
                int d = Integer.parseInt(sc.nextLine());
                if (validarData(d, this.mes, this.ano)) { this.dia = d; break; }
                System.out.println("Incorreto. Redigite.");
            } catch (NumberFormatException e) {
                System.out.println("Apenas números.");
            }
        }
    }

    public void entraMes() {
        
        Scanner sc = new Scanner(System.in);
        
        
        while (true) {
            
            try {
                System.out.print("Novo mês: ");
                int m = Integer.parseInt(sc.nextLine());
                if (validarData(this.dia, m, this.ano)) { this.mes = m; break; }
                System.out.println("Incorreto. Redigite.");
            } catch (NumberFormatException e) {
                System.out.println("Apenas números.");
            }
        }
    }

    public void entraAno() {
        
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            try {
                
                System.out.print("Novo ano: ");
                int a = Integer.parseInt(sc.nextLine());
                if (validarData(this.dia, this.mes, a)) { this.ano = a; break; }
                System.out.println("Incorreto. Redigite.");
                
            } catch (NumberFormatException e) {
                System.out.println("Apenas números.");
            }
        }
    }



    public String mostra1() {
        return String.format("%02d/%02d/%04d", this.dia, this.mes, this.ano);
    }

    public String mostra2() {
        
        return String.format("%02d/%s/%04d", this.dia, MESES_EXTENSO[this.mes], this.ano);
    }

    public boolean bissexto() {
        
        
        return (this.ano % 4 == 0 && this.ano % 100 != 0) || (this.ano % 400 == 0);
    }

    public int diasTranscorridos() {
        int total = 0;
        
        for (int i = 1; i < this.mes; i++) {
            
            if (i == 2 && bissexto()) {
                total += 29;
            } else {
                total += DIAS_POR_MES[i];
                
            }
        }
        total += this.dia;
        return total;
    }

    public void apresentaDataAtual() {
        
        Date data = new Date();
        DateFormat df = DateFormat.getDateInstance(DateFormat.FULL);
        System.out.println("Data atual: " + df.format(data));
    }

    private boolean validarData(int d, int m, int a) {
        if (a <= 0 || m < 1 || m > 12 || d < 1) return false;
        int limite = DIAS_POR_MES[m];
        if (m == 2 && ((a % 4 == 0 && a % 100 != 0) || (a % 400 == 0))) limite = 29;
        return d <= limite;
    }
}
