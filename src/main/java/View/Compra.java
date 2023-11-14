package View;

import Model.Veiculo;
import Servicos.ServicoVeiculos;
import java.awt.Color;
import java.awt.Label;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.ListModel;
import javax.swing.event.ListDataListener;

public class Compra extends javax.swing.JPanel {

    public Compra() {
        initComponents();
        anuciarCarros();
    }

    JFrame filtroCompras = new JFrame();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pesquisarTxt = new javax.swing.JTextField();
        pesquisarBtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        volksCheck = new javax.swing.JCheckBox();
        bmwCheck = new javax.swing.JCheckBox();
        AudiCheck = new javax.swing.JCheckBox();
        mitsubishiCheck = new javax.swing.JCheckBox();
        hondaCheck = new javax.swing.JCheckBox();
        toyotaCheck = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        nissanCheck = new javax.swing.JCheckBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaCarros = new javax.swing.JList<>();

        setBackground(new java.awt.Color(102, 102, 102));

        pesquisarTxt.setBackground(new java.awt.Color(255, 255, 255));
        pesquisarTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pesquisarTxt.setForeground(new java.awt.Color(204, 204, 204));
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pesquisarTxtMouseClicked(evt);
            }
        });
        pesquisarTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesquisarTxtActionPerformed(evt);
            }
        });

        pesquisarBtn.setBackground(new java.awt.Color(204, 204, 204));
        pesquisarBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pesquisarBtn.setForeground(new java.awt.Color(0, 0, 0));
        pesquisarBtn.setText("Pesquisar");
        pesquisarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesquisarBtnActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Até:");

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        volksCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        volksCheck.setForeground(new java.awt.Color(255, 255, 255));
        volksCheck.setText("Volkswgem");

        bmwCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        bmwCheck.setForeground(new java.awt.Color(255, 255, 255));
        bmwCheck.setText("BMW");

        AudiCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        AudiCheck.setForeground(new java.awt.Color(255, 255, 255));
        AudiCheck.setText("Audi");
        AudiCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AudiCheckActionPerformed(evt);
            }
        });

        mitsubishiCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        mitsubishiCheck.setForeground(new java.awt.Color(255, 255, 255));
        mitsubishiCheck.setText("Mitsubishi");

        hondaCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        hondaCheck.setForeground(new java.awt.Color(255, 255, 255));
        hondaCheck.setText("Honda");

        toyotaCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        toyotaCheck.setForeground(new java.awt.Color(255, 255, 255));
        toyotaCheck.setText("Toyota");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Marca");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Ano");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("De:");

        jButton1.setBackground(new java.awt.Color(204, 204, 204));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("Procurar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        nissanCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nissanCheck.setForeground(new java.awt.Color(255, 255, 255));
        nissanCheck.setText("Nissan");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addGap(82, 82, 82))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(volksCheck)
                            .addComponent(AudiCheck)
                            .addComponent(bmwCheck)
                            .addComponent(mitsubishiCheck)
                            .addComponent(hondaCheck))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel4)
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(toyotaCheck)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(nissanCheck)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(volksCheck)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AudiCheck)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(bmwCheck)
                        .addGap(18, 18, 18)
                        .addComponent(mitsubishiCheck))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(hondaCheck)
                .addGap(18, 18, 18)
                .addComponent(toyotaCheck)
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nissanCheck)
                    .addComponent(jButton1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        listaCarros.setBackground(new java.awt.Color(51, 51, 51));
        listaCarros.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listaCarros.setForeground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setViewportView(listaCarros);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pesquisarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 497, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pesquisarBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 669, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pesquisarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pesquisarBtn))
                .addGap(44, 44, 44)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 432, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(35, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void pesquisarTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pesquisarTxtMouseClicked
        pesquisarTxt.setText("");
        pesquisarTxt.setForeground(Color.BLACK);
    }//GEN-LAST:event_pesquisarTxtMouseClicked

    private void pesquisarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesquisarBtnActionPerformed
        ServicoVeiculos servico = new ServicoVeiculos();
        ArrayList<Veiculo> veiculos = servico.pesquisaVeiculo(pesquisarTxt.getText());
        DefaultListModel<Veiculo> listaVeiculos = new DefaultListModel();
        listaCarros.setModel(listaVeiculos);
        for (int i = 0; i < veiculos.size(); i++) {
            listaVeiculos.addElement(veiculos.get(i));
        }

    }//GEN-LAST:event_pesquisarBtnActionPerformed

    private void pesquisarTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesquisarTxtActionPerformed
        pesquisarTxt.setText("");
    }//GEN-LAST:event_pesquisarTxtActionPerformed

    private void AudiCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AudiCheckActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AudiCheckActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void anuciarCarros() {
        ServicoVeiculos servico = new ServicoVeiculos();
        ArrayList<Veiculo> veiculos = servico.mostraVeiculos();
        DefaultListModel<Veiculo> listaVeiculos = new DefaultListModel();
        listaCarros.setModel(listaVeiculos);
        for (int i = 0; i < veiculos.size(); i++) {
            listaVeiculos.addElement(veiculos.get(i));
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox AudiCheck;
    private javax.swing.JCheckBox bmwCheck;
    private javax.swing.JCheckBox hondaCheck;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JList<Veiculo> listaCarros;
    private javax.swing.JCheckBox mitsubishiCheck;
    private javax.swing.JCheckBox nissanCheck;
    private javax.swing.JButton pesquisarBtn;
    private javax.swing.JTextField pesquisarTxt;
    private javax.swing.JCheckBox toyotaCheck;
    private javax.swing.JCheckBox volksCheck;
    // End of variables declaration//GEN-END:variables
}
