package View;

import javax.swing.ButtonGroup;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class FormasPagamento extends javax.swing.JPanel {

    private ButtonGroup btnGroup;

    public FormasPagamento() {
        initComponents();
        btnGroup = new ButtonGroup();
        btnGroup.add(pixBtn);
        btnGroup.add(CartaoBtn);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        pixBtn = new javax.swing.JRadioButton();
        CartaoBtn = new javax.swing.JRadioButton();
        jLabel2 = new javax.swing.JLabel();
        nomePortTxt = new javax.swing.JTextField();
        numeroTxt = new javax.swing.JTextField();
        agenciaTxt = new javax.swing.JTextField();
        dataValidadeTxt = new javax.swing.JFormattedTextField();
        NomeLbl = new javax.swing.JLabel();
        AgenciaLbl = new javax.swing.JLabel();
        NumeroLbl = new javax.swing.JLabel();
        dataValidadeLbl = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(102, 102, 102));

        jButton1.setBackground(new java.awt.Color(204, 204, 204));
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("VOLTAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Selecione a forma de pagamento:");

        pixBtn.setForeground(new java.awt.Color(255, 255, 255));
        pixBtn.setText("Pix");
        pixBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pixBtnActionPerformed(evt);
            }
        });

        CartaoBtn.setForeground(new java.awt.Color(255, 255, 255));
        CartaoBtn.setText("Cartão de crédito");
        CartaoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CartaoBtnActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Dados do cartão de crédito");

        nomePortTxt.setForeground(new java.awt.Color(204, 204, 204));
        nomePortTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nomePortTxtActionPerformed(evt);
            }
        });

        numeroTxt.setForeground(new java.awt.Color(204, 204, 204));

        agenciaTxt.setForeground(new java.awt.Color(204, 204, 204));

        dataValidadeTxt.setForeground(new java.awt.Color(204, 204, 204));
        try {
            dataValidadeTxt.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        NomeLbl.setForeground(new java.awt.Color(255, 255, 255));
        NomeLbl.setText("Nome");

        AgenciaLbl.setForeground(new java.awt.Color(255, 255, 255));
        AgenciaLbl.setText("Agência");

        NumeroLbl.setForeground(new java.awt.Color(255, 255, 255));
        NumeroLbl.setText("Número");

        dataValidadeLbl.setForeground(new java.awt.Color(255, 255, 255));
        dataValidadeLbl.setText("Data de validade");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("PIX");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sla.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(86, 86, 86)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jLabel3))
                    .addComponent(jButton1)
                    .addComponent(pixBtn)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel4))
                    .addComponent(CartaoBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(150, 150, 150))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(NomeLbl)
                            .addComponent(AgenciaLbl)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(NumeroLbl)
                                    .addComponent(dataValidadeLbl))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(14, 14, 14)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(agenciaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(numeroTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(nomePortTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(dataValidadeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(67, 67, 67))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jButton1)
                        .addGap(40, 40, 40))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(17, 17, 17)
                        .addComponent(pixBtn))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nomePortTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NomeLbl))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AgenciaLbl)
                    .addComponent(agenciaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CartaoBtn))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(numeroTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NumeroLbl))
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dataValidadeLbl)
                    .addComponent(dataValidadeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(101, 101, 101))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void CartaoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CartaoBtnActionPerformed
        nomePortTxt.setEnabled(true);
        agenciaTxt.setEnabled(true);
        dataValidadeTxt.setEnabled(true);
        numeroTxt.setEnabled(true);

        Icon icon = new ImageIcon("src\\main\\resources\\sla.png");
        jLabel4.setIcon(icon);
    }//GEN-LAST:event_CartaoBtnActionPerformed

    private void pixBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pixBtnActionPerformed
        nomePortTxt.setEnabled(false);
        agenciaTxt.setEnabled(false);
        dataValidadeTxt.setEnabled(false);
        numeroTxt.setEnabled(false);

        Icon icon = new ImageIcon("src\\main\\resources\\pix.png");
        jLabel4.setIcon(icon);
    }//GEN-LAST:event_pixBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        TelaAtendimento.trocaPainel("compra", null);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void nomePortTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nomePortTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nomePortTxtActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AgenciaLbl;
    private javax.swing.JRadioButton CartaoBtn;
    private javax.swing.JLabel NomeLbl;
    private javax.swing.JLabel NumeroLbl;
    private javax.swing.JTextField agenciaTxt;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel dataValidadeLbl;
    private javax.swing.JFormattedTextField dataValidadeTxt;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField nomePortTxt;
    private javax.swing.JTextField numeroTxt;
    private javax.swing.JRadioButton pixBtn;
    // End of variables declaration//GEN-END:variables
}
