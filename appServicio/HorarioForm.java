package appServicio;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

public class HorarioForm extends JFrame {

    // CAMPOS
    private JTextField campoProfe = new JTextField(15);
    private JTextField campoGrupo = new JTextField(4);
    private JTextField campoAsign = new JTextField(20);
    private JTextField campoHoras = new JTextField(9);

    // BOTONES
    private JButton btnGuardar = new JButton("Guardar");
    private JButton btnModificar = new JButton("Modificar");
    private JButton btnEliminar = new JButton("Eliminar");
    private JButton btnLimpiar = new JButton("Limpiar");

    // LISTA EN MEMORIA
    private ArrayList<Profesor> listaHorario = new ArrayList<>();

    // TABLA
    private DefaultTableModel modelo;
    private JTable tabla;


    //INTERFAZ
    public HorarioForm() {

        super("Horario escolar");
        setLayout(new BorderLayout(10,10));

        //PANEL ENCABEZADO
        ImageIcon logoFESC = new ImageIcon(getClass().getResource("/appServicio/logo_fesc.png"));
        Image img = logoFESC.getImage().getScaledInstance(60,60,Image.SCALE_SMOOTH);
        JLabel imagen = new JLabel(new ImageIcon(img));

        ImageIcon logoInfo = new ImageIcon(getClass().getResource("/appServicio/logo_info.png"));
        Image img2 = logoInfo.getImage().getScaledInstance(60,60,Image.SCALE_SMOOTH);
        JLabel imagen2 = new JLabel(new ImageIcon(img2));

        JLabel titulo = new JLabel("Sistema de horario escolar");
        titulo.setFont(new Font("Arial",Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        JPanel pnlCentro = new JPanel(new BorderLayout());
        pnlCentro.setOpaque(false);
        pnlCentro.add(titulo, BorderLayout.CENTER);

        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(new Color(0,0,45));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));

        panelHeader.add(imagen, BorderLayout.WEST);
        panelHeader.add(imagen2, BorderLayout.EAST);
        panelHeader.add(pnlCentro, BorderLayout.CENTER);

        // PANEL FORMULARIO
        JPanel panelCampos = new JPanel(new GridLayout(4,2,8,8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
        panelCampos.setBackground(Color.WHITE);
        panelCampos.add(new JLabel("Nombre del profesor:"));
        panelCampos.add(campoProfe);
        panelCampos.add(new JLabel("Grupo"));
        panelCampos.add(campoGrupo);
        panelCampos.add(new JLabel("Asignatura"));
        panelCampos.add(campoAsign);
        panelCampos.add(new JLabel("Horario"));
        panelCampos.add(campoHoras);

        //PANEL BOTONES
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER,10,15));
        panelBtn.setBackground(Color.WHITE);
        panelBtn.add(btnGuardar);
        panelBtn.add(btnModificar);
        panelBtn.add(btnLimpiar);
        panelBtn.add(btnEliminar);

        //PANEL SUPERIOR
        JPanel pnlSuperior = new JPanel(new BorderLayout());
        pnlSuperior.add(panelHeader, BorderLayout.NORTH);
        pnlSuperior.add(panelCampos, BorderLayout.CENTER);
        pnlSuperior.add(panelBtn, BorderLayout.SOUTH);

        // TABLA
        String[] columnas = {"#","Profesor","Grupo","Asignatura","Horario"};

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Bloquea edición directa
            }
        };

        tabla = new JTable(modelo);
        JTableHeader headerTbl = tabla.getTableHeader();
        headerTbl.setBackground(new Color(0,0,45));
        headerTbl.setForeground(Color.white);
        tabla.setBackground(Color.WHITE);

        tabla.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(150);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(150);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(100);

        JScrollPane scrollTbl = new JScrollPane(tabla);
        scrollTbl.setBorder(new EmptyBorder(0, 10, 10, 10));
        add(pnlSuperior, BorderLayout.NORTH);
        add(scrollTbl, BorderLayout.CENTER);


        // EVENTOS
        configurarEventos();

        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BorderLayout());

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
                        listaHorario.size(),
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
                campoProfe.setText(modelo.getValueAt(fila, 1).toString());
                campoGrupo.setText(modelo.getValueAt(fila, 2).toString());
                campoAsign.setText(modelo.getValueAt(fila, 3).toString());
                campoHoras.setText(modelo.getValueAt(fila, 4).toString());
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

                    modelo.setValueAt(p.getNombre(), fila, 1);
                    modelo.setValueAt(p.getGrupo(), fila, 2);
                    modelo.setValueAt(p.getAsignatura(), fila, 3);
                    modelo.setValueAt(p.getHorario(), fila, 4);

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
                    for (int i = 0; i < modelo.getRowCount(); i++) {
                        modelo.setValueAt(i + 1, i, 0);
                    }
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

