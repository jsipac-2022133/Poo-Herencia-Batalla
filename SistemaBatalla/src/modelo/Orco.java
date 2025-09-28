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
class Orco extends Enemigo {

    public Orco(boolean esJefe) {
        super("Orco", 60, 15, esJefe);
    }

    @Override
    public String mensajeInicio() {
        return "¡" + nombre + " ruge ferozmente!";
    }

    @Override
    public String mensajeMuerte() {
        return nombre + " cae con un último rugido...";
    }

    @Override
    public void habilidadEspecial(Batalla batalla) {

        int bonusAtaque = esJefe ? 15 : 8;
        ataque += bonusAtaque;
        Batalla.agregarAccion(nombre + " entra en furia (+" + bonusAtaque + " ataque)");

        if (esJefe) {

            List<Combatiente> jugadores = batalla.getJugadoresVivos();
            for (Combatiente jugador : jugadores) {
                jugador.recibirDaño(10);
            }
            Batalla.agregarAccion("¡" + nombre + " golpea el suelo causando daño a todos!");
        }
    }
}
