/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author SIPAC
 */
public abstract class Combatiente {

    protected String nombre;
    protected int vidaMaxima;
    protected int vidaActual;
    protected int ataque;
    protected boolean estaVivo;

    public Combatiente(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vidaMaxima = vida;
        this.vidaActual = vida;
        this.ataque = ataque;
        this.estaVivo = true;
    }

    // Métodos abstractos que deben implementar las subclases
    public abstract String mensajeInicio();

    public abstract String mensajeMuerte();

    public abstract void tomarTurno(Batalla batalla);

    public abstract void habilidadEspecial(Batalla batalla);

    public void atacar(Combatiente objetivo) {
        int daño = calcularDaño();
        objetivo.recibirDaño(daño);
        Batalla.agregarAccion(nombre + " ataca a " + objetivo.nombre + " causando " + daño + " de daño");
    }

    protected int calcularDaño() {
        return ataque + (int) (Math.random() * 5);
    }

    public void recibirDaño(int daño) {
        vidaActual = Math.max(0, vidaActual - daño);
        if (vidaActual == 0) {
            estaVivo = false;
            Batalla.agregarAccion(nombre + " ha sido derrotado!");
        }
    }

    public void curar(int cantidad) {
        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
        Batalla.agregarAccion(nombre + " se cura " + cantidad + " puntos de vida");
    }

    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public boolean estaVivo() {
        return estaVivo;
    }

    @Override
    public String toString() {
        return nombre + " (Vida: " + vidaActual + "/" + vidaMaxima + ")";
    }
}
