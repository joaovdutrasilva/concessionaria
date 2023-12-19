package View;

import Model.Funcionario;
import Servicos.ServicoFuncionario;
import java.util.ArrayList;
import javax.swing.DefaultListModel;

public class VisualizaFuncionario extends javax.swing.JPanel {

    public VisualizaFuncionario() {
        initComponents();
        preencheFuncionarios();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        funcionariosList = new javax.swing.JList<>();

        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Kombi.png"))); // NOI18N

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/titulo.png"))); // NOI18N

        funcionariosList.setBackground(new java.awt.Color(51, 51, 51));
        funcionariosList.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        funcionariosList.setForeground(new java.awt.Color(255, 255, 255));
        funcionariosList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                funcionariosListMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(funcionariosList);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 527, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)))
                .addContainerGap(49, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(104, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void funcionariosListMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_funcionariosListMouseClicked
        TelaAtendimento.trocaPainel("opcoes funcionario", null);
    }//GEN-LAST:event_funcionariosListMouseClicked

    private void preencheFuncionarios() {
        ServicoFuncionario sf = new ServicoFuncionario();
        ArrayList<Funcionario> funcionario = sf.mostraFuncionarios();
        DefaultListModel<Funcionario> listaFuncionarios = new DefaultListModel<>();
        funcionariosList.setModel(listaFuncionarios);
        for (int i = 0; i < funcionario.size(); i++) {
            listaFuncionarios.addElement(funcionario.get(i));
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JList<Funcionario> funcionariosList;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
