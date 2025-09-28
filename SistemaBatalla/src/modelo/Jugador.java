/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author SIPAC
 */
public abstract class Jugador extends Combatiente {

    protected Map<String, Integer> items;

    public Jugador(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
        this.items = new HashMap<>();
        inicializarItems();
    }

    protected abstract void inicializarItems();

    public void usarItem(String item, List<Combatiente> objetivos) {
        if (items.containsKey(item) && items.get(item) > 0) {
            items.put(item, items.get(item) - 1);
            efectoItem(item, objetivos);
        }
    }

    protected void efectoItem(String item, List<Combatiente> objetivos) {
        switch (item) {
            case "Poción de Vida":
                for (Combatiente c : objetivos) {
                    c.curar(30);
                }
                break;
            case "Poción de Fuerza":
                for (Combatiente c : objetivos) {
                    c.ataque += 10;
                    Batalla.agregarAccion(c.nombre + " aumenta su ataque en 10");
                }
                break;
            case "Elixir Supremo":
                for (Combatiente c : objetivos) {
                    c.curar(50);
                }
                break;
            case "Bomba":
                for (Combatiente c : objetivos) {
                    c.recibirDaño(25);
                }
                Batalla.agregarAccion("¡Explosión! Daña a los enemigos cercanos");
                break;
        }
    }

    public Map<String, Integer> getItems() {
        return items;
    }

    @Override
    public void tomarTurno(Batalla batalla) {

    }
}
