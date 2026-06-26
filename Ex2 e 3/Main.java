/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package consultaagendada;

// Ex 3 Arhthur Godoy e Emerson Oliveira


public class Main {
    public static void main(String[] args) {
        StringBuilder resultado = new StringBuilder();

        
        System.out.println("--- Instanciando p1 ---");
        ConsultaAgendada p1 = new ConsultaAgendada(14, 30, 0, 15, 10, 2023, "Joao Pernalonga da Silva", "Dr. Patolino");

        
        resultado.append("Propriedades de p1:\n");
        resultado.append("Data: ").append(p1.getData()).append("\n");
        resultado.append("Hora: ").append(p1.getHora()).append("\n");
        resultado.append("Paciente: ").append(p1.getNomePaciente()).append("\n");
        resultado.append("Medico: ").append(p1.getNomeMedico()).append("\n\n");
        System.out.print(resultado.toString());

        
        System.out.println("--- Instanciando p2 ---");
        ConsultaAgendada p2 = new ConsultaAgendada();

        StringBuilder propsP2 = new StringBuilder();
        propsP2.append("Propriedades de p2:\n");
        propsP2.append("Data: ").append(p2.getData()).append("\n");
        propsP2.append("Hora: ").append(p2.getHora()).append("\n");
        propsP2.append("Paciente: ").append(p2.getNomePaciente()).append("\n");
        propsP2.append("Medico: ").append(p2.getNomeMedico()).append("\n\n");
        System.out.print(propsP2.toString());
        resultado.append(propsP2);

        
        System.out.println("--- Alterando propriedades de p1 ---");
        p1.setData();
        p1.setHora();
        p1.setNomePaciente();
        p1.setNomeMedico();
        
        StringBuilder propsP1Alt = new StringBuilder();
        propsP1Alt.append("Propriedades de p1 alteradas:\n");
        propsP1Alt.append("Data: ").append(p1.getData()).append("\n");
        propsP1Alt.append("Hora: ").append(p1.getHora()).append("\n");
        propsP1Alt.append("Paciente: ").append(p1.getNomePaciente()).append("\n");
        propsP1Alt.append("Medico: ").append(p1.getNomeMedico()).append("\n\n");
        System.out.print(propsP1Alt.toString());
        resultado.append(propsP1Alt);

        
        String qtdConsultas = "Quantidade final de consultas: " + p1.getAmostra() + "\n";
        System.out.print(qtdConsultas);
        resultado.append(qtdConsultas);

        
        
    }
}

