/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

import controlador.ControladorJuego;
import javax.swing.SwingUtilities;

/**
 * @author SIPAC
 */
public class Principal {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {

                System.out.println("===========================================");
                System.out.println("    SISTEMA DE BATALLA - INICIANDO    ");
                System.out.println("===========================================");

                ControladorJuego controlador = new ControladorJuego();

                System.out.println("Juego iniciado correctamente.");
            }
        });
    }
}
