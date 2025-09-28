/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

/**
 *
 * @author SIPAC
 */
class Esqueleto extends Enemigo {

    public Esqueleto(boolean esJefe) {
        super("Esqueleto", 45, 12, esJefe);
    }

    @Override
    public String mensajeInicio() {
        return "¡" + nombre + " hace crujir sus huesos amenazadoramente!";
    }

    @Override
    public String mensajeMuerte() {
        return nombre + " se desmorona en un montón de huesos...";
    }

    @Override
    public void habilidadEspecial(Batalla batalla) {
        // Habilidad: Drenar vida
        List<Combatiente> jugadores = batalla.getJugadoresVivos();
        if (!jugadores.isEmpty()) {
            Combatiente objetivo = jugadores.get((int) (Math.random() * jugadores.size()));
            int vidaDrenada = esJefe ? 20 : 12;
            objetivo.recibirDaño(vidaDrenada);
            curar(vidaDrenada / 2);
            Batalla.agregarAccion(nombre + " drena la vida de " + objetivo.nombre);

            if (esJefe) {

                Batalla.agregarAccion("¡" + nombre + " invoca refuerzos!");

            }
        }
    }
}
