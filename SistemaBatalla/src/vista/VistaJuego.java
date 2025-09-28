/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import javax.swing.*;
import java.awt.*;
import modelo.*;

/**
 *
 * @author SIPAC
 */
public class VistaJuego extends JFrame {

    private JPanel panelEstado;
    private JPanel panelAcciones;
    private JTextArea areaHistorial;
    private JLabel labelTurno;
    private JButton btnAtacar;
    private JButton btnHabilidad;
    private JButton btnItem;
    private JButton btnPasar;
    private DefaultListModel<String> modeloJugadores;
    private DefaultListModel<String> modeloEnemigos;
    private JList<String> listaJugadores;
    private JList<String> listaEnemigos;

    public VistaJuego() {
        inicializarComponentes();
        configurarVentana();
    }

    private void inicializarComponentes() {

        setLayout(new BorderLayout());

        panelEstado = new JPanel(new GridLayout(1, 3));

        modeloJugadores = new DefaultListModel<>();
        listaJugadores = new JList<>(modeloJugadores);
        listaJugadores.setBorder(BorderFactory.createTitledBorder("Jugadores"));

        modeloEnemigos = new DefaultListModel<>();
        listaEnemigos = new JList<>(modeloEnemigos);
        listaEnemigos.setBorder(BorderFactory.createTitledBorder("Enemigos"));

        areaHistorial = new JTextArea(5, 30);
        areaHistorial.setEditable(false);
        JScrollPane scrollHistorial = new JScrollPane(areaHistorial);
        scrollHistorial.setBorder(BorderFactory.createTitledBorder("Últimas Acciones"));

        panelEstado.add(new JScrollPane(listaJugadores));
        panelEstado.add(scrollHistorial);
        panelEstado.add(new JScrollPane(listaEnemigos));

        panelAcciones = new JPanel(new FlowLayout());

        labelTurno = new JLabel("Turno de: ");
        btnAtacar = new JButton("Atacar");
        btnHabilidad = new JButton("Habilidad Especial");
        btnItem = new JButton("Usar Ítem");
        btnPasar = new JButton("Pasar Turno");

        panelAcciones.add(labelTurno);
        panelAcciones.add(btnAtacar);
        panelAcciones.add(btnHabilidad);
        panelAcciones.add(btnItem);
        panelAcciones.add(btnPasar);

        add(panelEstado, BorderLayout.CENTER);
        add(panelAcciones, BorderLayout.SOUTH);
    }

    private void configurarVentana() {
        setTitle("Sistema de Batalla RPG");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    public void actualizarVista(Batalla batalla) {

        modeloJugadores.clear();
        for (Combatiente jugador : batalla.getJugadores()) {
            String estado = jugador.estaVivo() ? "" : " [MUERTO]";
            modeloJugadores.addElement(jugador.toString() + estado);
        }

        modeloEnemigos.clear();
        for (Combatiente enemigo : batalla.getEnemigos()) {
            String estado = enemigo.estaVivo() ? "" : " [MUERTO]";
            modeloEnemigos.addElement(enemigo.toString() + estado);
        }

        StringBuilder historial = new StringBuilder();
        for (String accion : batalla.getHistorialAcciones()) {
            historial.append(accion).append("\n");
        }
        areaHistorial.setText(historial.toString());

        Combatiente actual = batalla.getCombatienteActual();
        if (actual != null) {
            labelTurno.setText("Turno de: " + actual.getNombre());

            boolean esJugador = actual instanceof Jugador;
            btnAtacar.setEnabled(esJugador);
            btnHabilidad.setEnabled(esJugador);
            btnItem.setEnabled(esJugador && actual instanceof Jugador);
            btnPasar.setEnabled(esJugador);
        }

        repaint();
    }

    public JButton getBtnAtacar() {
        return btnAtacar;
    }

    public JButton getBtnHabilidad() {
        return btnHabilidad;
    }

    public JButton getBtnItem() {
        return btnItem;
    }

    public JButton getBtnPasar() {
        return btnPasar;
    }

    public JList<String> getListaEnemigos() {
        return listaEnemigos;
    }
}
