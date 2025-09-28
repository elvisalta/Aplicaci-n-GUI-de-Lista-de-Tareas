import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ListaTareasGUI extends JFrame {

    private DefaultListModel<String> listaModelo;
    private JList<String> listaTareas;
    private JTextField campoTarea;
    private JButton botonAñadir, botonCompletar, botonEliminar;

    public ListaTareasGUI() {
        setTitle("Lista de Tareas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelArriba = new JPanel();
        panelArriba.setLayout(new BorderLayout());

        campoTarea = new JTextField();
        panelArriba.add(campoTarea, BorderLayout.CENTER);

        botonAñadir = new JButton("Añadir Tarea");
        panelArriba.add(botonAñadir, BorderLayout.EAST);

        add(panelArriba, BorderLayout.NORTH);

        listaModelo = new DefaultListModel<>();
        listaTareas = new JList<>(listaModelo);
        listaTareas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaTareas.setCellRenderer(new TareaRenderer());

        add(new JScrollPane(listaTareas), BorderLayout.CENTER);

        JPanel panelAbajo = new JPanel();
        botonCompletar = new JButton("Marcar como Completada");
        botonEliminar = new JButton("Eliminar Tarea");
        panelAbajo.add(botonCompletar);
        panelAbajo.add(botonEliminar);

        add(panelAbajo, BorderLayout.SOUTH);

        botonAñadir.addActionListener(e -> añadirTarea());
        campoTarea.addActionListener(e -> añadirTarea());
        botonCompletar.addActionListener(e -> marcarComoCompletada());
        botonEliminar.addActionListener(e -> eliminarTarea());

        listaTareas.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    marcarComoCompletada();
                }
            }
        });
    }

    private void añadirTarea() {
        String tarea = campoTarea.getText().trim();
        if (!tarea.isEmpty()) {
            listaModelo.addElement(tarea);
            campoTarea.setText("");
        }
    }

    private void marcarComoCompletada() {
        int index = listaTareas.getSelectedIndex();
        if (index != -1) {
            String tarea = listaModelo.getElementAt(index);
            if (!tarea.startsWith("✔ ")) {
                listaModelo.set(index, "✔ " + tarea);
            }
        }
    }

    private void eliminarTarea() {
        int index = listaTareas.getSelectedIndex();
        if (index != -1) {
            listaModelo.remove(index);
        }
    }

    private class TareaRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                                                      int index, boolean isSelected,
                                                      boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index,
                                                                       isSelected, cellHasFocus);
            String tarea = value.toString();
            if (tarea.startsWith("✔ ")) {
                label.setForeground(Color.GRAY);
                label.setFont(label.getFont().deriveFont(Font.ITALIC | Font.STRIKETHRU));
            } else {
                label.setForeground(Color.BLACK);
                label.setFont(label.getFont().deriveFont(Font.PLAIN));
            }
            return label;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ListaTareasGUI().setVisible(true);
        });
    }
}
