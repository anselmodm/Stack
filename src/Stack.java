//@ADM_21APR2026 Exercicio Módulo 1: JAVA. Tema 6 - Tarefa7: Stack - Pilhas
public class Stack {
    private String[] items;
    private int size;

    public Stack(int capacidade) {
        items = new String[capacidade];
    }

    // metodo push - adicionar um item
    public void push(String i) {
        if (size == items.length) {
            System.out.println("Pilha chaia, sem espaço para: " + i);
        } else {
            items[size++] = i;
        }
    }

    //metodo pop - remover o ultimo
    public String pop() {
        if (size == 0) {
            System.out.println("A pilha esta vazia");
            return null;
        }


        String ultimo = items[size - 1];
        items[size - 1] = null;
        size--;

        return ultimo;

    }

    //listar os itens

    public void listar() {
        if (size == 0) {
            System.out.println("Pilha vazia.");
            return;
        }
        System.out.println("Lista dos itens:");
        for (int i = 0; i < size; i++) {
            System.out.println(items[i]);
        }

    }
}
