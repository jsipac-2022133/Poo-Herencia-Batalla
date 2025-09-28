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
public abstract class Enemigo extends Combatiente {

    protected boolean esJefe;

    public Enemigo(String nombre, int vida, int ataque, boolean esJefe) {
        super(nombre, vida, ataque);
        this.esJefe = esJefe;
        if (esJefe) {
            this.vidaMaxima *= 2;
            this.vidaActual = vidaMaxima;
            this.ataque = (int) (ataque * 1.5);
            this.nombre = "Jefe " + nombre;
        }
    }

    public boolean esJefe() {
        return esJefe;
    }

    @Override
    public void tomarTurno(Batalla batalla) {

        if (Math.random() < 0.3) {
            habilidadEspecial(batalla);
        } else {

            List<Combatiente> jugadoresVivos = batalla.getJugadoresVivos();
            if (!jugadoresVivos.isEmpty()) {
                Combatiente objetivo = jugadoresVivos.get((int) (Math.random() * jugadoresVivos.size()));
                atacar(objetivo);
            }
        }
    }
}
