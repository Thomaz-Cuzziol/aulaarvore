package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static class node{
        int value;
        node left, rigth;
        node(int value){this.value = value; }
    }

    public static void main(String[] args) {
    node root = new node( 10);
    root.left = new node(5);
    root.rigth = new node(15);

    root.left.left = new node(2);
    root.left.rigth = new node(7);

    root.rigth.rigth = new node(20);
        System.out.println("arvore criada");
        System.out.println("raiz; " + root.value);
        System.out.println("filho esquerdo:" + root.left.value);
        System.out.println("filho direito: " + root.rigth.value);

    }
}