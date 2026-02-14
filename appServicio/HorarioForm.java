    package appServicio;

    import javax.swing.*;
    import javax.swing.table.DefaultTableModel;
    import java.awt.*;
    import java.util.ArrayList;

    public class HorarioForm extends JFrame {

        JTextField campoProfe = new JTextField(15);
        JTextField campoGrupo= new JTextField(4);
        JTextField campoAsign = new JTextField(20);
        JTextField campoHoras= new JTextField(9);
        JButton btnGuardar = new JButton("Guardar");

        ArrayList<Profesor> listaHorario = new ArrayList<>();

        public HorarioForm() throws HeadlessException {

            super("Horario escolar");

            setLayout(new BorderLayout(10,10));

            JPanel panel = new JPanel(new GridLayout(5,2,8,8));
            panel.add(new JLabel("Nombre del profesor: "));
            panel.add(campoProfe);

            panel.add(new JLabel("Grupo: "));
            panel.add(campoGrupo);

            panel.add(new JLabel("Asignatura: "));
            panel.add(campoAsign);

            panel.add(new JLabel("Horario: "));
            panel.add(campoHoras);

            panel.add(new JLabel());
            panel.add(btnGuardar);

            String[] columnas = {"Profesor","Grupo","Asignatura","Horario"};
            DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
            JTable tabla = new JTable(modelo);

            JScrollPane scrollTbl = new JScrollPane(tabla);

            btnGuardar.addActionListener(event -> {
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

                    campoProfe.setText("");
                    campoGrupo.setText("");
                    campoAsign.setText("");
                    campoHoras.setText("");

                    JOptionPane.showMessageDialog(this, "Registrado correctamente");

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(
                            this, "El grupo debe ser un número", "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            });

            add(panel, BorderLayout.NORTH);
            add(scrollTbl, BorderLayout.CENTER);
            setSize(600, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);
        }

        public static void main(String[] args) {
            new HorarioForm();
        }
    }
