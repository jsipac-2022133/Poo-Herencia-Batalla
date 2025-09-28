/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author SIPAC
 */
public class Explorador extends Jugador {

    public Explorador(String nombre) {
        super(nombre, 80, 18);
    }

    @Override
    protected void inicializarItems() {
        items.put("Poción de Vida", 5);
        items.put("Poción de Fuerza", 3);
        items.put("Elixir Supremo", 2);
        items.put("Bomba", 2);
    }

    @Override
    public String mensajeInicio() {
        return "¡" + nombre + " prepara su arsenal de herramientas!";
    }

    @Override
    public String mensajeMuerte() {
        return nombre + " se desvanece en las sombras...";
    }

    @Override
    public void habilidadEspecial(Batalla batalla) {

        Batalla.agregarAccion(nombre + " entra en modo evasivo");

        curar(15);
    }
}
