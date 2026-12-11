/************** Projeto Grupo Cantares *********************
 * Objetivo: Criar um sistema de agendamento para o grupo
 * Data: 10/12/2026
 * Autor: Matheus Cabral
 * Versão: 1.0* 
************************************************************/


package main.java.com.Projeto;


import java.util.Scanner;

class main{
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int option;

        do{
            System.out.println("\n=== Grupo Cantares ====");
            System.out.println("1. Cadastrar Evento");
            System.out.println("0. Sair do Sistema");
            System.out.println("=========================");
            
            System.out.print("Escolha uma opção: ");
            option = input.nextInt();

            switch(option){
                
                case 0:
                    System.out.println("Saindo do Sistema!");
                    break;

                case 1:
                    cadastrarEvento(input);
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        }while (option != 0 && option != 1);

        input.close();
    }

    static void cadastrarEvento(Scanner input){
        input.nextLine();

        int option;
        do {
            System.out.println("=========================");
            System.out.println("\nDeseja Cadastrar um ensaio ou ensinamento Bíblico?");
            System.out.println("1. Ensaio");
            System.out.println("2. Ensinamento Bíblico");
            System.out.println("=========================\n");

            System.out.print("Digite sua opção: ");
            option = input.nextInt();
        
            if (option == 1){
                System.out.println("\nEnsaio");
            
            } else if (option == 2){
                System.out.println("\nEnsinamento Bíblico");
            
            } else {
                System.out.println("\nOpção inválida.");
            }

        } while (option != 1 && option != 2);

    }
}