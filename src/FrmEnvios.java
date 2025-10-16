import Envios.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmEnvios extends JFrame {

    private GestorEnvios gestor;
    private JTable tblAgregar, tblEliminar;
    private JTextField txtRemitente, txtId, txtPeso, txtDistancia;
    private JComboBox<TiposEnvio> cmbTipoEnvio;
    private JTabbedPane pestañas;

    public FrmEnvios() {
        gestor = new GestorEnvios();

        setTitle("Gestión de Envíos");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JToolBar barra = new JToolBar();

        ImageIcon iconAgregar = new ImageIcon(
                new ImageIcon(getClass().getResource("/iconos/AgregarEnvio.png"))
                        .getImage()
                        .getScaledInstance(70, 70, Image.SCALE_SMOOTH));
        JButton btnAgregar = new JButton(iconAgregar);
        btnAgregar.setToolTipText("Ir a pestaña Agregar Envío");
        btnAgregar.addActionListener(e -> pestañas.setSelectedIndex(0));
        barra.add(btnAgregar);

        ImageIcon iconEliminar = new ImageIcon(
                new ImageIcon(getClass().getResource("/iconos/EliminarEnvio.png"))
                        .getImage()
                        .getScaledInstance(70, 70, Image.SCALE_SMOOTH));
        JButton btnEliminar = new JButton(iconEliminar);
        btnEliminar.setToolTipText("Ir a pestaña Eliminar Envío");
        btnEliminar.addActionListener(e -> pestañas.setSelectedIndex(1));
        barra.add(btnEliminar);

        add(barra, BorderLayout.NORTH);

        pestañas = new JTabbedPane();
        pestañas.addTab("Agregar Envío", crearPanelAgregar());
        pestañas.addTab("Eliminar Envío", crearPanelEliminar());
        add(pestañas, BorderLayout.CENTER);
    }

    private JPanel crearPanelAgregar() {
        JPanel pnlAgregar = new JPanel(new BorderLayout());

        JPanel formAgregar = new JPanel(null);
        formAgregar.setPreferredSize(new Dimension(getWidth(), 140));

        JLabel lblRem = new JLabel("Remitente:");
        lblRem.setBounds(20, 15, 100, 25);
        formAgregar.add(lblRem);

        txtRemitente = new JTextField();
        txtRemitente.setBounds(110, 15, 150, 25);
        formAgregar.add(txtRemitente);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(280, 15, 50, 25);
        formAgregar.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(330, 15, 100, 25);
        formAgregar.add(txtId);

        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setBounds(20, 55, 100, 25);
        formAgregar.add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(110, 55, 100, 25);
        formAgregar.add(txtPeso);

        JLabel lblDist = new JLabel("Distancia (km):");
        lblDist.setBounds(220, 55, 100, 25);
        formAgregar.add(lblDist);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(330, 55, 100, 25);
        formAgregar.add(txtDistancia);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(450, 15, 50, 25);
        formAgregar.add(lblTipo);

        cmbTipoEnvio = new JComboBox<>(TiposEnvio.values());
        cmbTipoEnvio.setBounds(500, 15, 150, 25);
        formAgregar.add(cmbTipoEnvio);

        JButton btnGuardar = new JButton("Guardar Envío");
        btnGuardar.setBounds(500, 55, 150, 30);
        btnGuardar.addActionListener(e -> agregarEnvio());
        formAgregar.add(btnGuardar);

        tblAgregar = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] { "ID", "Remitente", "Tipo", "Costo" }));
        JScrollPane scrollAgregar = new JScrollPane(tblAgregar);

        pnlAgregar.add(formAgregar, BorderLayout.NORTH);
        pnlAgregar.add(scrollAgregar, BorderLayout.CENTER);

        return pnlAgregar;
    }

    private JPanel crearPanelEliminar() {
        JPanel pnlEliminar = new JPanel(new BorderLayout());

        tblEliminar = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] { "ID", "Remitente", "Tipo", "Costo" }));
        JScrollPane scrollEliminar = new JScrollPane(tblEliminar);

        JButton btnEliminarSel = new JButton("Eliminar Seleccionado");
        btnEliminarSel.addActionListener(e -> eliminarEnvio());

        pnlEliminar.add(scrollEliminar, BorderLayout.CENTER);
        pnlEliminar.add(btnEliminarSel, BorderLayout.SOUTH);

        return pnlEliminar;
    }

    private void agregarEnvio() {
        try {
            String remitente = txtRemitente.getText();
            String id = txtId.getText();
            double peso = Double.parseDouble(txtPeso.getText());
            double distancia = Double.parseDouble(txtDistancia.getText());
            TiposEnvio tipo = (TiposEnvio) cmbTipoEnvio.getSelectedItem();


            Envio nuevo = switch (tipo) {
                case Aereo -> new Env_Aereo(remitente, id, peso, distancia);
                case Terrestre -> new Env_Terrestre(remitente, id, peso, distancia);
                case Maritimo -> new Env_Maritimo(remitente, id, peso, distancia);
            };

            gestor.agregarEnvio(nuevo);
            actualizarTablas();
            JOptionPane.showMessageDialog(this, "Su envío se agregado correctamente.");
            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, " Error: Por favor verifica los datos numéricos.");
        }
    }

    private void eliminarEnvio() {
        int fila = tblEliminar.getSelectedRow();
        if (fila >= 0) {
            String id = tblEliminar.getValueAt(fila, 0).toString();
            gestor.eliminarEnvio(id);
            actualizarTablas();
            JOptionPane.showMessageDialog(this, "Se ha eliminado el envio: " + id);
        } else {
            JOptionPane.showMessageDialog(this, " Debe seleccionar un envio para poder eliminarlo.");
        }
    }

    private void actualizarTablas() {
        actualizarTabla((DefaultTableModel) tblAgregar.getModel());
        actualizarTabla((DefaultTableModel) tblEliminar.getModel());
    }

    private void actualizarTabla(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        for (Envio e : gestor.getListaEnvios()) {
            modelo.addRow(new Object[] {
                    e.getId(),
                    e.getRemitente(),
                    e.getClass().getSimpleName(),
                    e.calcularcosto()
            });
        }
    }

    private void limpiarCampos() {
        txtRemitente.setText("");
        txtId.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
        cmbTipoEnvio.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmEnvios().setVisible(true));
    }
}
