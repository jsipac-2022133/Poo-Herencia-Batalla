/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SIPAC
 */
public class Batalla {

    private List<Combatiente> jugadores;
    private List<Combatiente> enemigos;
    private List<Combatiente> todosLosCombatientes;
    private int turnoActual;
    private static List<String> historialAcciones;
    private boolean batallaTerminada;
    private String resultado;

    public Batalla() {
        jugadores = new ArrayList<>();
        enemigos = new ArrayList<>();
        todosLosCombatientes = new ArrayList<>();
        historialAcciones = new ArrayList<>();
        turnoActual = 0;
        batallaTerminada = false;
    }

    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
        todosLosCombatientes.add(jugador);
    }

    public void generarEnemigosAleatorios() {
        int cantidadEnemigos = 1 + (int) (Math.random() * 3);

        for (int i = 0; i < cantidadEnemigos; i++) {
            boolean esJefe = Math.random() < 0.3;
            Enemigo enemigo;

            if (Math.random() < 0.5) {
                enemigo = new Orco(esJefe);
            } else {
                enemigo = new Esqueleto(esJefe);
            }

            enemigos.add(enemigo);
            todosLosCombatientes.add(enemigo);
        }
    }

    public static void agregarAccion(String accion) {
        historialAcciones.add(accion);
        if (historialAcciones.size() > 3) {
            historialAcciones.remove(0);
        }
    }

    public void verificarFinBatalla() {
        boolean jugadoresVivos = jugadores.stream().anyMatch(Combatiente::estaVivo);
        boolean enemigosVivos = enemigos.stream().anyMatch(Combatiente::estaVivo);

        if (!jugadoresVivos) {
            batallaTerminada = true;
            resultado = "¡Derrota! Los enemigos han ganado.";
        } else if (!enemigosVivos) {
            batallaTerminada = true;
            resultado = "¡Victoria! Has derrotado a todos los enemigos.";
        }
    }

    public Combatiente getCombatienteActual() {
        if (turnoActual < todosLosCombatientes.size()) {
            Combatiente actual = todosLosCombatientes.get(turnoActual);
            if (!actual.estaVivo()) {
                avanzarTurno();
                return getCombatienteActual();
            }
            return actual;
        }
        return null;
    }

    public void avanzarTurno() {
        turnoActual = (turnoActual + 1) % todosLosCombatientes.size();
    }

    public List<Combatiente> getJugadores() {
        return jugadores;
    }

    public List<Combatiente> getEnemigos() {
        return enemigos;
    }

    public List<Combatiente> getJugadoresVivos() {
        return jugadores.stream().filter(Combatiente::estaVivo).collect(java.util.stream.Collectors.toList());
    }

    public List<Combatiente> getEnemigosVivos() {
        return enemigos.stream().filter(Combatiente::estaVivo).collect(java.util.stream.Collectors.toList());
    }

    public List<String> getHistorialAcciones() {
        return new ArrayList<>(historialAcciones);
    }

    public boolean isBatallaTerminada() {
        return batallaTerminada;
    }

    public String getResultado() {
        return resultado;
    }
}
