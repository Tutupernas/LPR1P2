/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package consultaagendada;

// Ex 2 Arhthur Godoy e Emerson Oliveira

public class ConsultaAgendada {
    private Data data;
    private Hora hora;
    private String nomePaciente;
    private String nomeMedico;
    private static int quantidade = 0;

    public ConsultaAgendada() {
        this.data = new Data();
        this.hora = new Hora();

        System.out.println("--- Cadastro de Consulta ---");
        this.data.setData();
        this.hora.setHora();

        Data.scanner.nextLine(); // consumir o restante da linha apos os numeros
        System.out.print("Digite o nome do paciente: ");
        this.nomePaciente = Data.scanner.nextLine();

        System.out.print("Digite o nome do medico: ");
        this.nomeMedico = Data.scanner.nextLine();

        quantidade++;
    }

    public ConsultaAgendada(int h, int mi, int s, int d, int m, int a, String p, String med) {
        this.hora = new Hora(h, mi, s);
        this.data = new Data(d, m, a);
        this.nomePaciente = p;
        this.nomeMedico = med;
        quantidade++;
    }

    public ConsultaAgendada(Data d, Hora h, String p, String m) {
        this.data = d;
        this.hora = h;
        this.nomePaciente = p;
        this.nomeMedico = m;
        quantidade++;
    }

    public void setData(int a, int b, int c) {
        this.data.setData(a, b, c);
    }

    public void setData() {
        this.data.setData();
    }

    public void setHora(int a, int b, int c) {
        this.hora.setHora(a, b, c);
    }

    public void setHora() {
        this.hora.setHora();
    }

    public void setNomePaciente(String p) {
        this.nomePaciente = p;
    }

    public void setNomePaciente() {
        Data.scanner.nextLine(); // consumir o restante da linha apos os numeros
        System.out.print("Digite o novo nome do paciente: ");
        this.nomePaciente = Data.scanner.nextLine();
    }

    public void setNomeMedico(String m) {
        this.nomeMedico = m;
    }

    public void setNomeMedico() {
        System.out.print("Digite o novo nome do medico: ");
        this.nomeMedico = Data.scanner.nextLine();
    }

    public int getAmostra() {
        return quantidade;
    }

    public String getData() {
        return this.data.getData();
    }

    public String getHora() {
        return this.hora.getHoraFormatada();
    }

    public String getNomePaciente() {
        return this.nomePaciente;
    }

    public String getNomeMedico() {
        return this.nomeMedico;
    }
}

