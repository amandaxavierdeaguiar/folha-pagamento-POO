package financeiro_funcionario.model;

public class Empregado {
    private String nome;
    private String departamento;
    private double horasTrabalhadas = 0.0;
    private double horasExtras = 0.0;
    private double valorHora = 0.0;
    private double valorHoraExtra = 0.0;
    private boolean bonus = false;

    public Empregado(){

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(double horasExtras) {
        this.horasExtras = horasExtras;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    public double getValorHoraExtra() {
        return valorHoraExtra;
    }

    public void setValorHoraExtra(double valorHoraExtra) {
        this.valorHoraExtra = valorHoraExtra;
    }

    public void inserirDados(String nome, String departamento, double horasTrabalhadas, double horasExtras, double valorHora, double valorHoraExtra){
        this.nome = nome;
        this.departamento = departamento;
        this.horasTrabalhadas = horasTrabalhadas;
        this.horasExtras = horasExtras;
        this.valorHora = valorHora;
        this.valorHoraExtra = valorHoraExtra;
    }

    public void mostrarDados(){
        System.out.println("Nome: " + this.nome);
        System.out.println("Departamento: " + this.departamento);
        System.out.println("Horas trabalhadas: " + this.horasTrabalhadas);
        System.out.println("Horas extras: " + this.horasExtras);
        System.out.println("Valor hora: " + this.valorHora);
        System.out.println("Valor hora extra: " + this.valorHoraExtra);
    }

    public double salarioBase(){
        double salarioBase = this.horasTrabalhadas * this.valorHora;
        
        return salarioBase;
    }

    public double salarioExtras(){
        double salarioExtras = this.horasExtras * this.valorHoraExtra;
        
        return salarioExtras;
    }

    public double calculaSalarioMensalBonus(String departamento){
        this.departamento = departamento;
        double salarioBonus = 0.0;
        
        if(departamento.equals("Direção")){
            this.bonus = true;
            salarioBonus = this.salarioBase() * 0.1;
        }else{
            System.out.println("Sem direito a bônus");
        }

        return salarioBonus;
    }

    public void folhaPagamento(){
        System.out.println("\n---- Folha de pagamento ----\n");
        System.out.println("Nome: " + this.nome);
        System.out.println("Departamento: " + this.departamento);
        System.out.println("Horas trabalhadas: " + this.horasTrabalhadas);
        System.out.println("Horas extras: " + this.horasExtras);
        System.out.println("Valor hora: " + this.valorHora);
        System.out.println("Valor hora extra: " + this.valorHoraExtra);
        System.out.println("Salário base: " + this.salarioBase());
        System.out.println("Valor de horas extras: " + this.salarioExtras());

        if(this.bonus == true){
            double soma = this.salarioBase() + this.salarioExtras() + this.calculaSalarioMensalBonus(this.departamento);

            System.out.println("Aplicado bônus para diretor de 10% em cima do salário base");

            System.out.println("Total do salário com bônus: " + soma);
        } else{
            double soma = this.salarioBase() + this.salarioExtras();

            System.out.println("Total do salário: " + soma);
        }
    }
}
