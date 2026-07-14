import java.util.Scanner;

//@ADM_21APR2026 Exercicio Módulo 1: JAVA. Tema 6 - Tarefa7: Stack - Pilhas
public class Main {
    public static void main(String[] args) {

        //introduzir a capacidade
       // Scanner in = new Scanner(System.in);
       // System.out.println("Introduza a capacidade da pilha: ");
       // int capacidade = in.nextInt();

        // cria a Pilha
        Stack myStack = new Stack(3);


        // void add(String i) deve aceitar e guardar o item na coleção
        myStack.push("Prato fundo");
        myStack.push("Prato raso");
        myStack.push("Pires");
        myStack.listar();

        // retirar os items
        System.out.println("Primeiro item retirado: "+myStack.pop());
        System.out.println("Segundo item retirado: "+myStack.pop());
        System.out.println("Terceiro item retirado: "+myStack.pop());
        //listar o que sobrou
        myStack.listar();

    }


}