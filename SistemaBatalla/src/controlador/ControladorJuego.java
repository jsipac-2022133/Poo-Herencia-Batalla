package controlador;

import javax.swing.JOptionPane;
import javax.swing.Timer;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import modelo.Batalla;
import modelo.Enemigo;
import modelo.Combatiente;
import modelo.Explorador;
import modelo.Guerrero;
import modelo.Jugador;
import vista.VistaJuego;

/**
 *
 * @author SIPAC
 */
public class ControladorJuego {

    private Batalla batalla;
    private VistaJuego vista;

    public ControladorJuego() {
        vista = new VistaJuego();
        inicializarJuego();
        configurarEventos();
        vista.setVisible(true);
    }

    private void inicializarJuego() {
        batalla = new Batalla();

        // Crear jugador
        String[] opciones = {"Guerrero", "Explorador"};
        String nombre = JOptionPane.showInputDialog("Ingresa el nombre de tu personaje:");
        if (nombre == null || nombre.trim().isEmpty()) {
            nombre = "Héroe";
        }

        int opcion = JOptionPane.showOptionDialog(null, "Elige tu clase:", "Selección de Clase",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        Jugador jugador;
        if (opcion == 0) {
            jugador = new Guerrero(nombre);
        } else {
            jugador = new Explorador(nombre);
        }

        batalla.agregarJugador(jugador);
        batalla.generarEnemigosAleatorios();

        Batalla.agregarAccion("¡La batalla comienza!");
        Batalla.agregarAccion(jugador.mensajeInicio());
        for (Combatiente enemigo : batalla.getEnemigos()) {
            Batalla.agregarAccion(enemigo.mensajeInicio());
        }

        vista.actualizarVista(batalla);
        procesarTurnosEnemigos();
    }

    private void configurarEventos() {
        vista.getBtnAtacar().addActionListener(e -> {
            List<Combatiente> enemigosVivos = batalla.getEnemigosVivos();
            if (!enemigosVivos.isEmpty()) {
                Combatiente objetivo = seleccionarObjetivo(enemigosVivos);
                if (objetivo != null) {
                    Combatiente jugadorActual = batalla.getCombatienteActual();
                    jugadorActual.atacar(objetivo);
                    finalizarTurnoJugador();
                }
            }
        });

        vista.getBtnHabilidad().addActionListener(e -> {
            Combatiente jugadorActual = batalla.getCombatienteActual();
            jugadorActual.habilidadEspecial(batalla);
            finalizarTurnoJugador();
        });

        vista.getBtnItem().addActionListener(e -> {
            if (batalla.getCombatienteActual() instanceof Jugador) {
                manejarUsoItem();
            }
        });

        vista.getBtnPasar().addActionListener(e -> {
            Batalla.agregarAccion(batalla.getCombatienteActual().getNombre() + " pasa su turno");
            finalizarTurnoJugador();
        });
    }

    private Combatiente seleccionarObjetivo(List<Combatiente> objetivos) {
        String[] nombres = objetivos.stream().map(Combatiente::getNombre).toArray(String[]::new);
        String seleccion = (String) JOptionPane.showInputDialog(vista, "Selecciona un objetivo:",
                "Elegir Objetivo", JOptionPane.QUESTION_MESSAGE, null, nombres, nombres[0]);

        if (seleccion != null) {
            return objetivos.stream()
                    .filter(c -> c.getNombre().equals(seleccion))
                    .findFirst()
                    .orElse(null);
        }
        return null;
    }

    private void manejarUsoItem() {
        Jugador jugador = (Jugador) batalla.getCombatienteActual();
        Map<String, Integer> items = jugador.getItems();

        List<String> itemsDisponibles = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            if (entry.getValue() > 0) {
                itemsDisponibles.add(entry.getKey() + " (" + entry.getValue() + ")");
            }
        }

        if (itemsDisponibles.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No tienes ítems disponibles");
            return;
        }

        String seleccion = (String) JOptionPane.showInputDialog(vista, "Selecciona un ítem:",
                "Usar Ítem", JOptionPane.QUESTION_MESSAGE, null,
                itemsDisponibles.toArray(new String[0]), itemsDisponibles.get(0));

        if (seleccion != null) {
            String nombreItem = seleccion.split(" \\(")[0];

            // Determinar objetivos según el ítem
            List<Combatiente> objetivos = new ArrayList<>();
            if (nombreItem.equals("Bomba")) {
                objetivos = batalla.getEnemigosVivos();
            } else {
                objetivos.add(jugador);
            }

            jugador.usarItem(nombreItem, objetivos);
            finalizarTurnoJugador();
        }
    }

    private void finalizarTurnoJugador() {
        batalla.verificarFinBatalla();

        if (batalla.isBatallaTerminada()) {
            vista.actualizarVista(batalla);
            JOptionPane.showMessageDialog(vista, batalla.getResultado());
            System.exit(0);
        } else {
            batalla.avanzarTurno();
            vista.actualizarVista(batalla);
            procesarTurnosEnemigos();
        }
    }

    private void procesarTurnosEnemigos() {
        Timer timer = new Timer(1500, null);
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Combatiente actual = batalla.getCombatienteActual();

                if (actual instanceof Enemigo && actual.estaVivo()) {
                    actual.tomarTurno(batalla);
                    batalla.verificarFinBatalla();

                    if (batalla.isBatallaTerminada()) {
                        vista.actualizarVista(batalla);
                        JOptionPane.showMessageDialog(vista, batalla.getResultado());
                        timer.stop();
                        System.exit(0);
                    } else {
                        batalla.avanzarTurno();
                        vista.actualizarVista(batalla);

                        if (batalla.getCombatienteActual() instanceof Jugador) {
                            timer.stop();
                        }
                    }
                } else {

                    batalla.avanzarTurno();
                    vista.actualizarVista(batalla);

                    if (batalla.getCombatienteActual() instanceof Jugador) {
                        timer.stop();
                    }
                }
            }
        });

        if (batalla.getCombatienteActual() instanceof Enemigo) {
            timer.start();
        }
    }
}
