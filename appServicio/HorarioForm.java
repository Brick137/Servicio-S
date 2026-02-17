package appServicio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class HorarioForm extends JFrame {

    // Campos
    private JTextField campoProfe = new JTextField(15);
    private JTextField campoGrupo = new JTextField(4);
    private JTextField campoAsign = new JTextField(20);
    private JTextField campoHoras = new JTextField(9);

    // Botones
    private JButton btnGuardar = new JButton("Guardar");
    private JButton btnModificar = new JButton("Modificar");
    private JButton btnEliminar = new JButton("Eliminar");
    private JButton btnLimpiar = new JButton("Limpiar");

    // Lista en memoria
    private ArrayList<Profesor> listaHorario = new ArrayList<>();

    // Tabla
    private DefaultTableModel modelo;
    private JTable tabla;

    public HorarioForm() {

        super("Horario escolar");
        setLayout(new BorderLayout(10,10));

        // PANEL FORMULARIO
        JPanel panel = new JPanel(new GridLayout(7,2,8,8));

        panel.add(new JLabel("Nombre del profesor: "));
        panel.add(campoProfe);

        panel.add(new JLabel("Grupo: "));
        panel.add(campoGrupo);

        panel.add(new JLabel("Asignatura: "));
        panel.add(campoAsign);

        panel.add(new JLabel("Horario: "));
        panel.add(campoHoras);

        panel.add(btnGuardar);
        panel.add(btnLimpiar);

        panel.add(btnModificar);
        panel.add(btnEliminar);


        // TABLA
        String[] columnas = {"Profesor","Grupo","Asignatura","Horario"};

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Bloquea edición directa
            }
        };

        tabla = new JTable(modelo);
        JScrollPane scrollTbl = new JScrollPane(tabla);

        // EVENTOS
        configurarEventos();

        add(panel, BorderLayout.NORTH);
        add(scrollTbl, BorderLayout.CENTER);

        setSize(650, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void configurarEventos() {

        // GUARDAR
        btnGuardar.addActionListener(e -> {
            try {
                int grupo = Integer.parseInt(campoGrupo.getText());

                Profesor p = new Profesor(
                        campoProfe.getText(),
                        grupo,
                        campoAsign.getText(),
                        campoHoras.getText()
                );

                listaHorario.add(p);

                modelo.addRow(new Object[]{
                        p.getNombre(),
                        p.getGrupo(),
                        p.getAsignatura(),
                        p.getHorario()
                });

                limpiarCampos();

                JOptionPane.showMessageDialog(this, "Registrado correctamente");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "El grupo debe ser un número",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // CARGAR DATOS AL SELECCIONAR FILA
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();

            if (fila >= 0) {
                campoProfe.setText(modelo.getValueAt(fila, 0).toString());
                campoGrupo.setText(modelo.getValueAt(fila, 1).toString());
                campoAsign.setText(modelo.getValueAt(fila, 2).toString());
                campoHoras.setText(modelo.getValueAt(fila, 3).toString());
            }
        });

        // MODIFICAR
        btnModificar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();

            if (fila >= 0) {
                try {
                    int grupo = Integer.parseInt(campoGrupo.getText());

                    Profesor p = listaHorario.get(fila);

                    p.setNombre(campoProfe.getText());
                    p.setGrupo(grupo);
                    p.setAsignatura(campoAsign.getText());
                    p.setHorario(campoHoras.getText());

                    modelo.setValueAt(p.getNombre(), fila, 0);
                    modelo.setValueAt(p.getGrupo(), fila, 1);
                    modelo.setValueAt(p.getAsignatura(), fila, 2);
                    modelo.setValueAt(p.getHorario(), fila, 3);

                    limpiarCampos();
                    tabla.clearSelection();

                    JOptionPane.showMessageDialog(this, "Registro modificado");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "El grupo debe ser un número",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }

            } else {
                JOptionPane.showMessageDialog(this,
                        "Seleccione un registro para modificar",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // ELIMINAR
        btnEliminar.addActionListener(e -> {

            int fila = tabla.getSelectedRow();

            if (fila >= 0) {

                int confirmacion = JOptionPane.showConfirmDialog(
                        this,
                        "¿Seguro que deseas eliminar este registro?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirmacion == JOptionPane.YES_OPTION) {
                    listaHorario.remove(fila);
                    modelo.removeRow(fila);

                    limpiarCampos();
                    JOptionPane.showMessageDialog(this, "Registro eliminado");
                }

            } else {
                JOptionPane.showMessageDialog(this,
                        "Seleccione un registro para eliminar",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // LIMPIAR
        btnLimpiar.addActionListener(e -> {
            limpiarCampos();
            tabla.clearSelection();
        });
    }



    private void limpiarCampos() {
        campoProfe.setText("");
        campoGrupo.setText("");
        campoAsign.setText("");
        campoHoras.setText("");
    }

    public static void main(String[] args) {
        new HorarioForm();
    }
}

