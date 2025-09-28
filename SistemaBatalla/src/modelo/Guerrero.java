/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author SIPAC
 */
public class Guerrero extends Jugador {

    public Guerrero(String nombre) {
        super(nombre, 120, 25);
    }

    @Override
    protected void inicializarItems() {
        items.put("Poción de Vida", 3);
        items.put("Poción de Fuerza", 2);
    }

    @Override
    public String mensajeInicio() {
        return "¡" + nombre + " desenvaina su espada con determinación!";
    }

    @Override
    public String mensajeMuerte() {
        return nombre + " ha caído en batalla...";
    }

    @Override
    public void habilidadEspecial(Batalla batalla) {

        ataque += 15;
        Batalla.agregarAccion(nombre + " se prepara para un ataque devastador (+15 ataque)");
    }
}
