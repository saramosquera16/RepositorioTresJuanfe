package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        String rojo="\u001B31[m";
        String amarillo="\u001B[33m";
        String azul="\u001B[34m";
        String purpura="\u001B[35m";
        String negro="\u001B[30m";

        System.out.println(purpura+"*** FABRICA DE LICORES DE ANTIOQUIA\uD83C\uDF7B **");
        System.out.println("*************************************");

        Scanner leerdato = new Scanner(System.in);

        System.out.println("Bienvenido: ");
        System.out.println("Ingresa tu usuario\uD83D\uDC69\u200D\uD83D\uDCBB: ");
        String nombreUsuario=leerdato.nextLine();

        System.out.println("Ingresa tu contraseña\uD83D\uDD10: ");
        String contraseñaUsuario=leerdato.nextLine();


        System.out.println("El usuario ingresado fue: "+nombreUsuario);
        System.out.println("La contraseña ingresada fue:"+contraseñaUsuario);

    }
}