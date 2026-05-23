package financeiro_funcionario;

import financeiro_funcionario.model.Empregado;
import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int op;

        Empregado empregado = new Empregado();

        do{
            System.out.println("\n---- MENU ----\n");
            System.out.println("[ 1 ] - Inserir dados do Funcionário");
            System.out.println("[ 2 ] - Ver todos os dados do Funcionário");
            System.out.println("[ 3 ] - Ver Horas trabalhadas do Funcionário");
            System.out.println("[ 4 ] - Ver Horas Extras do Funcionário");
            System.out.println("[ 5 ] - Ver ContraCheque do Funcionário");
            System.out.println("[ 0 ] - Sair");
            System.out.println("O que deseja fazer? ");

            op = in.nextInt();
            switch (op) {
                case 1:
                    System.out.println("---- DADOS FUNCIONARIO ----");
                    in.nextLine(); 
                    System.out.println("Nome: ");
                    String nome = in.nextLine();
                    System.out.println("Departamento: ");
                    String departamento = in.nextLine();
                    System.out.println("Horas trabalhadas: ");
                    String hTrabalhadas = in.nextLine().replace(",", ".");
                    double horasTrabalhadas = Double.parseDouble(hTrabalhadas);
                    System.out.println("Horas extras: ");
                    String hExtras = in.nextLine().replace(",", ".");
                    double horasExtras = Double.parseDouble(hExtras);
                    System.out.println("Valor hora: ");
                    String vHora = in.nextLine().replace(",", ".");
                    double valorHora = Double.parseDouble(vHora);
                    System.out.println("Valor hora extra: ");
                    String vHoraExtra = in.nextLine().replace(",", ".");
                    double valorHoraExtra = Double.parseDouble(vHoraExtra);
                    
                    empregado.inserirDados(nome, departamento, horasTrabalhadas, horasExtras, valorHora, valorHoraExtra);
                    break;
                case 2:
                    empregado.mostrarDados();
                    break;
                case 3:
                    System.out.println("Horas trabalhadas: " + empregado.getHorasTrabalhadas());
                    break;
                case 4:
                    System.out.println("Horas extras: " + empregado.getHorasExtras());
                    break;
                case 5:
                    empregado.folhaPagamento();
                    break;
                default:
                    break;
            }

        } while(op != 0);
    }
}