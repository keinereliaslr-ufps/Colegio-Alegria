package vista;

import controlador.ControladorEleccion;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import modelo.CandidatoPersonero;
import modelo.CandidatoRepresentante;
import modelo.TipoAnimal;

public class VentanaPrincipal extends JFrame {

    private ControladorEleccion controlador;

    private JComboBox<String> cbPersonero;
    private JComboBox<String> cbRepresentante;
    private JCheckBox chkBlanco;
    private JCheckBox chkNulo;

    private JTextArea txtResumen;

    private JTextField txtNomP;
    private JTextField txtApeP;
    private JTextField txtGrupoP;
    private JTextField txtLemaP;
    private JSpinner spGradoP;
    private JSpinner spTarjetonP;

    private JTextField txtMascotaNom;
    private JTextField txtMascotaGen;
    private JSpinner spMascotaEdad;
    private JTextField txtMascotaCual;
    private JComboBox<TipoAnimal> cbTipoAnimal;

    // Campos para agregar representante
    private JTextField txtNomR;
    private JTextField txtApeR;
    private JTextField txtGrupoR;
    private JTextField txtLemaR;
    private JSpinner spGradoR;
    private JSpinner spTarjetonR;

    private JTextField txtNomF;
    private JTextField txtApeF;
    private JSpinner spGradoF;
    private JTextField txtGrupoF;

    public VentanaPrincipal(ControladorEleccion controlador) {
        this.controlador = controlador;
        initUI();
    }

    private void initUI() {
        setTitle("Elección del colegio");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 640);

        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelCentro.add(crearPanelVotar());
        panelCentro.add(crearPanelAgregar());

        txtResumen = new JTextArea();
        txtResumen.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtResumen);
        scroll.setBorder(BorderFactory.createTitledBorder("Resumen"));

        getContentPane().setLayout(new BorderLayout(10, 10));
        getContentPane().add(panelCentro, BorderLayout.CENTER);
        getContentPane().add(scroll, BorderLayout.SOUTH);
    }

    private JPanel crearPanelVotar() {
        JPanel p = new JPanel(new GridLayout(0, 1, 6, 6));
        p.setBorder(BorderFactory.createTitledBorder("Votar"));

        p.add(new JLabel("Personero:"));
        cbPersonero = new JComboBox<String>();
        p.add(cbPersonero);

        JButton btnVotarP = new JButton("Votar personero");
        btnVotarP.addActionListener(e -> controlador.votarPersonero(cbPersonero.getSelectedIndex()));
        p.add(btnVotarP);

        p.add(new JLabel("Representante:"));
        cbRepresentante = new JComboBox<String>();
        p.add(cbRepresentante);

        JButton btnVotarR = new JButton("Votar representante");
        btnVotarR.addActionListener(e -> controlador.votarRepresentante(cbRepresentante.getSelectedIndex()));
        p.add(btnVotarR);

        chkBlanco = new JCheckBox("No me convence nadie (blanco)");
        chkNulo = new JCheckBox("no quiero votar (nulo)");
        p.add(chkBlanco);
        p.add(chkNulo);

        JButton btnVotoEspecial = new JButton("Registrar eso");
        btnVotoEspecial.addActionListener(e -> {
            if (chkBlanco.isSelected()) {
                controlador.votarBlanco();
                chkBlanco.setSelected(false);
            }
            if (chkNulo.isSelected()) {
                controlador.votarNulo();
                chkNulo.setSelected(false);
            }
            if (!chkBlanco.isSelected() && !chkNulo.isSelected()) {
                
            }
        });
        p.add(btnVotoEspecial);

        return p;
    }

    private JPanel crearPanelAgregar() {
        JPanel p = new JPanel(new GridLayout(2, 1, 10, 10));
        p.setBorder(BorderFactory.createTitledBorder("Agregar candidatos (si toca...)"));

        p.add(crearPanelAgregarPersonero());
        p.add(crearPanelAgregarRepresentante());

        return p;
    }

    private JPanel crearPanelAgregarPersonero() {
        JPanel p = new JPanel(new GridLayout(0, 2, 6, 6));
        p.setBorder(BorderFactory.createTitledBorder("Nuevo personero"));

        txtNomP = new JTextField();
        txtApeP = new JTextField();
        spGradoP = new JSpinner(new SpinnerNumberModel(6, 1, 11, 1));
        txtGrupoP = new JTextField();
        txtLemaP = new JTextField();
        spTarjetonP = new JSpinner(new SpinnerNumberModel(3, 1, 99, 1));

        txtMascotaNom = new JTextField();
        txtMascotaGen = new JTextField();
        spMascotaEdad = new JSpinner(new SpinnerNumberModel(1, 0, 30, 1));
        txtMascotaCual = new JTextField();
        cbTipoAnimal = new JComboBox<TipoAnimal>(TipoAnimal.values());

        p.add(new JLabel("Nombre:"));
        p.add(txtNomP);
        p.add(new JLabel("Apellido:"));
        p.add(txtApeP);
        p.add(new JLabel("Grado:"));
        p.add(spGradoP);
        p.add(new JLabel("Grupo:"));
        p.add(txtGrupoP);
        p.add(new JLabel("Lema (lo que sea):"));
        p.add(txtLemaP);
        p.add(new JLabel("# Tarjetón:"));
        p.add(spTarjetonP);

        p.add(new JLabel("Mascota nombre:"));
        p.add(txtMascotaNom);
        p.add(new JLabel("Mascota género:"));
        p.add(txtMascotaGen);
        p.add(new JLabel("Mascota edad:"));
        p.add(spMascotaEdad);
        p.add(new JLabel("Mascota " + "cualidades:"));
        p.add(txtMascotaCual);
        p.add(new JLabel("Tipo mascota:"));
        p.add(cbTipoAnimal);

        JButton btn = new JButton("Agregar personero");
        btn.addActionListener(e -> {
            try {
                controlador.agregarPersonero(
                        txtNomP.getText(),
                        txtApeP.getText(),
                        (Integer) spGradoP.getValue(),
                        txtGrupoP.getText(),
                        txtLemaP.getText(),
                        (Integer) spTarjetonP.getValue(),
                        txtMascotaNom.getText(),
                        txtMascotaGen.getText(),
                        (Integer) spMascotaEdad.getValue(),
                        txtMascotaCual.getText(),
                        (TipoAnimal) cbTipoAnimal.getSelectedItem()
                );
                limpiarPersonero();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Algo salió raro. Revisa los datos.");
            }
        });

        p.add(new JLabel(""));
        p.add(btn);

        return p;
    }

    private JPanel crearPanelAgregarRepresentante() {
        JPanel p = new JPanel(new GridLayout(0, 2, 6, 6));
        p.setBorder(BorderFactory.createTitledBorder("Nuevo representante"));

        txtNomR = new JTextField();
        txtApeR = new JTextField();
        spGradoR = new JSpinner(new SpinnerNumberModel(6, 1, 11, 1));
        txtGrupoR = new JTextField();
        txtLemaR = new JTextField();
        spTarjetonR = new JSpinner(new SpinnerNumberModel(3, 1, 99, 1));

        txtNomF = new JTextField();
        txtApeF = new JTextField();
        spGradoF = new JSpinner(new SpinnerNumberModel(6, 1, 11, 1));
        txtGrupoF = new JTextField();

        p.add(new JLabel("Nombre:"));
        p.add(txtNomR);
        p.add(new JLabel("Apellido:"));
        p.add(txtApeR);
        p.add(new JLabel("Grado:"));
        p.add(spGradoR);
        p.add(new JLabel("Grupo:"));
        p.add(txtGrupoR);
        p.add(new JLabel("Lema:"));
        p.add(txtLemaR);
        p.add(new JLabel("# Tarjetón:"));
        p.add(spTarjetonR);

        p.add(new JLabel("Nombre fórmula:"));
        p.add(txtNomF);
        p.add(new JLabel("Apellido fórmula:"));
        p.add(txtApeF);
        p.add(new JLabel("Grado fórmula:"));
        p.add(spGradoF);
        p.add(new JLabel("Grupo fórmula:"));
        p.add(txtGrupoF);

        JButton btn = new JButton("Agregar representante");
        btn.addActionListener(e -> {
            try {
                controlador.agregarRepresentante(
                        txtNomR.getText(),
                        txtApeR.getText(),
                        (Integer) spGradoR.getValue(),
                        txtGrupoR.getText(),
                        txtLemaR.getText(),
                        (Integer) spTarjetonR.getValue(),
                        txtNomF.getText(),
                        txtApeF.getText(),
                        (Integer) spGradoF.getValue(),
                        txtGrupoF.getText()
                );
                limpiarRepresentante();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Algo salió raro. Revisa los datos.");
            }
        });

        p.add(new JLabel(""));
        p.add(btn);

        return p;
    }

    private void limpiarPersonero() {
        txtNomP.setText("");
        txtApeP.setText("");
        txtGrupoP.setText("");
        txtLemaP.setText("");
        txtMascotaNom.setText("");
        txtMascotaGen.setText("");
        txtMascotaCual.setText("");
    }

    private void limpiarRepresentante() {
        txtNomR.setText("");
        txtApeR.setText("");
        txtGrupoR.setText("");
        txtLemaR.setText("");
        txtNomF.setText("");
        txtApeF.setText("");
        txtGrupoF.setText("");
    }

    public void cargarPersoneros(ArrayList<CandidatoPersonero> lista) {
        DefaultComboBoxModel<String> m = new DefaultComboBoxModel<String>();
        for (int i = 0; i < lista.size(); i++) {
            m.addElement(lista.get(i).toString());
        }
        cbPersonero.setModel(m);
    }

    public void cargarRepresentantes(ArrayList<CandidatoRepresentante> lista) {
        DefaultComboBoxModel<String> m = new DefaultComboBoxModel<String>();
        for (int i = 0; i < lista.size(); i++) {
            m.addElement(lista.get(i).toString());
        }
        cbRepresentante.setModel(m);
    }

    public void mostrarResumen(int anio, int poblacion, CandidatoPersonero ganador, CandidatoPersonero menor,
                               Map<String, Integer> mapa) {
        StringBuilder sb = new StringBuilder();
        sb.append("Año: ").append(anio).append("\n");
        sb.append("Votos registrados: ").append(poblacion).append("\n\n");

        sb.append("Ganador personero: ");
        sb.append(ganador != null ? ganador.getNombreCompleto() + " (" + ganador.getVotos() + ")" : "nadie");
        sb.append("\n");

        sb.append("Menor votación personero: ");
        sb.append(menor != null ? menor.getNombreCompleto() + " (" + menor.getVotos() + ")" : "nadie");
        sb.append("\n\n");

        sb.append("Conteo (simple):\n");
        for (String k : mapa.keySet()) {
            sb.append("- ").append(k).append(": ").append(mapa.get(k)).append("\n");
        }

        txtResumen.setText(sb.toString());
    }
}
