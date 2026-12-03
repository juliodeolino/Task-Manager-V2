package com.mycompany.taskmanager.app;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
       

        do{
        
        System.out.println("==== GERENCIADOR DE TAREFAS ====");
        System.out.println("1. Criar nova Tarefa");
        System.out.println("2. Listar Tarefas");
        System.out.println("3. Marcar tarefa como concluida");
        System.out.println("5. Sair");

        opcao = sc.nextInt();
        sc.nextLine();

        
        }while(opcao != 5);

       
        sc.close();
    }
}