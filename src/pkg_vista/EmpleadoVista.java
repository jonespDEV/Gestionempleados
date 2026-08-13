/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pkg_vista;

import javax.swing.table.DefaultTableModel;

public class EmpleadoVista extends javax.swing.JFrame {
    public DefaultTableModel modeloTabla;
    public int idSeleccionado = -1;

    public EmpleadoVista() {
        initComponents();
        modeloTabla = new DefaultTableModel(
                new Object[]{"ID","Tipo","Nombre","Puesto","Salario Base","Pago Calculado"}, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        tabla.setModel(modeloTabla);
        cambiarPanelDetalle();
    }

    /*Muestra la tarjeta de campos correspondiente al tipo elegido en el combo button*/
    private void cambiarPanelDetalle(){
        java.awt.CardLayout cl = (java.awt.CardLayout) panelDetalle.getLayout();
        String tipo = (String) cbTipo.getSelectedItem();
        if ("Por Horas".equals(tipo)) {
            cl.show(panelDetalle, "PH");
        } else {
            cl.show(panelDetalle, "TC");
        }
    }

    private void cbTipoActionPerformed(java.awt.event.ActionEvent evt) {
        cambiarPanelDetalle();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblPuesto = new javax.swing.JLabel();
        txtPuesto = new javax.swing.JTextField();
        lblSalarioBase = new javax.swing.JLabel();
        txtSalarioBase = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        cbTipo = new javax.swing.JComboBox<>();
        cbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Tiempo Completo","Por Horas"}));

        panelDetalle = new javax.swing.JPanel();
        panelDetalle.setLayout(new java.awt.CardLayout());

        panelTiempoCompleto = new javax.swing.JPanel();
        lblBono = new javax.swing.JLabel();
        txtBono = new javax.swing.JTextField();

        panelPorHoras = new javax.swing.JPanel();
        lblHoras = new javax.swing.JLabel();
        txtHoras = new javax.swing.JTextField();
        lblPagoHora = new javax.swing.JLabel();
        txtPagoHora = new javax.swing.JTextField();

        btnGuardar = new javax.swing.JButton();
        btnConsultar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestión de Empleados");

        lblTitulo.setFont(new java.awt.Font("Verdana", 1, 16));
        lblTitulo.setText("Gestión de Empleados");

        lblNombre.setText("Nombre:");
        lblPuesto.setText("Puesto:");
        lblSalarioBase.setText("Salario Base:");
        lblTipo.setText("Tipo de Empleado:");

        cbTipo.addActionListener(evt -> cbTipoActionPerformed(evt));

        // ---- tarjeta Tiempo Completo ----
        lblBono.setText("Bono de Prestaciones:");
        javax.swing.GroupLayout panelTiempoCompletoLayout = new javax.swing.GroupLayout(panelTiempoCompleto);
        panelTiempoCompleto.setLayout(panelTiempoCompletoLayout);
        panelTiempoCompletoLayout.setHorizontalGroup(
            panelTiempoCompletoLayout.createSequentialGroup()
                .addComponent(lblBono)
                .addGap(5,5,5)
                .addComponent(txtBono, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        panelTiempoCompletoLayout.setVerticalGroup(
            panelTiempoCompletoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblBono)
                .addComponent(txtBono)
        );

        // ---- tarjeta Por Horas ----
        lblHoras.setText("Horas Trabajadas:");
        lblPagoHora.setText("Pago por Hora:");
        javax.swing.GroupLayout panelPorHorasLayout = new javax.swing.GroupLayout(panelPorHoras);
        panelPorHoras.setLayout(panelPorHorasLayout);
        panelPorHorasLayout.setHorizontalGroup(
            panelPorHorasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(panelPorHorasLayout.createSequentialGroup()
                    .addComponent(lblHoras)
                    .addGap(5,5,5)
                    .addComponent(txtHoras, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(panelPorHorasLayout.createSequentialGroup()
                    .addComponent(lblPagoHora)
                    .addGap(5,5,5)
                    .addComponent(txtPagoHora, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelPorHorasLayout.setVerticalGroup(
            panelPorHorasLayout.createSequentialGroup()
                .addGroup(panelPorHorasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHoras)
                    .addComponent(txtHoras))
                .addGap(8,8,8)
                .addGroup(panelPorHorasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPagoHora)
                    .addComponent(txtPagoHora))
        );

        panelDetalle.add(panelTiempoCompleto, "TC");
        panelDetalle.add(panelPorHoras, "PH");

        btnGuardar.setText("Guardar");
        btnConsultar.setText("Consultar");
        btnActualizar.setText("Actualizar");
        btnEliminar.setText("Eliminar");

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
            },
            new String [] {
                "ID", "Tipo", "Nombre", "Puesto", "Salario Base", "Pago Calculado"
            }
        ));
        jScrollPane1.setViewportView(tabla);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblNombre)
                        .addGap(5,5,5)
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblPuesto)
                        .addGap(5,5,5)
                        .addComponent(txtPuesto, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSalarioBase)
                        .addGap(5,5,5)
                        .addComponent(txtSalarioBase, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTipo)
                        .addGap(5,5,5)
                        .addComponent(cbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(panelDetalle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGuardar)
                        .addGap(10,10,10)
                        .addComponent(btnConsultar)
                        .addGap(10,10,10)
                        .addComponent(btnActualizar)
                        .addGap(10,10,10)
                        .addComponent(btnEliminar)))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addGap(15,15,15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNombre)
                            .addComponent(txtNombre))
                        .addGap(10,10,10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPuesto)
                            .addComponent(txtPuesto))
                        .addGap(10,10,10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblSalarioBase)
                            .addComponent(txtSalarioBase))
                        .addGap(10,10,10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTipo)
                            .addComponent(cbTipo))
                        .addGap(10,10,10)
                        .addComponent(panelDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20,20,20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnGuardar)
                            .addComponent(btnConsultar)
                            .addComponent(btnActualizar)
                            .addComponent(btnEliminar))))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnActualizar;
    public javax.swing.JButton btnConsultar;
    public javax.swing.JButton btnEliminar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JComboBox<String> cbTipo;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JLabel lblBono;
    public javax.swing.JLabel lblHoras;
    public javax.swing.JLabel lblNombre;
    public javax.swing.JLabel lblPagoHora;
    public javax.swing.JLabel lblPuesto;
    public javax.swing.JLabel lblSalarioBase;
    public javax.swing.JLabel lblTipo;
    public javax.swing.JLabel lblTitulo;
    public javax.swing.JPanel panelDetalle;
    public javax.swing.JPanel panelPorHoras;
    public javax.swing.JPanel panelTiempoCompleto;
    public javax.swing.JTable tabla;
    public javax.swing.JTextField txtBono;
    public javax.swing.JTextField txtHoras;
    public javax.swing.JTextField txtNombre;
    public javax.swing.JTextField txtPagoHora;
    public javax.swing.JTextField txtPuesto;
    public javax.swing.JTextField txtSalarioBase;
    // End of variables declaration//GEN-END:variables
}
