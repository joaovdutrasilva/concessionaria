package ViewCliente;

import Model.Cliente;
import Model.Veiculo;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class VisualizarVeiculo extends javax.swing.JPanel {

    Cliente cliente;
    Veiculo veiculoAtual;

    public VisualizarVeiculo(Cliente cliente, Veiculo veiculoAtual) {
        initComponents();
        this.cliente = cliente;
        this.veiculoAtual = veiculoAtual;
        mostraVeiculo();
    }

    private void mostraVeiculo() {
        Icon veiculo = new ImageIcon("src\\main\\resources\\" + veiculoAtual.getModelo() + ".png");
        veiculoLabel.setIcon(veiculo);
        marcaLabel.setText(veiculoAtual.getMarca());
        modeloLabel.setText(veiculoAtual.getModelo());
        precoLabel.setText("R$ " + veiculoAtual.getPreco() + "0");
        anoFabricacaoLabel.setText(veiculoAtual.getAnoabricacao() + "");
        corLabel.setText(veiculoAtual.getCor());
        placaLabel.setText(veiculoAtual.getPlaca());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        veiculoLabel = new javax.swing.JLabel();
        voltarBtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        modeloLabel = new javax.swing.JLabel();
        marcaLabel = new javax.swing.JLabel();
        precoLabel = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        anoFabricacaoLabel = new javax.swing.JLabel();
        corLabel = new javax.swing.JLabel();
        placaLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        veiculoLabel.setForeground(new java.awt.Color(0, 0, 0));

        voltarBtn.setBackground(new java.awt.Color(255, 255, 255));
        voltarBtn.setForeground(new java.awt.Color(0, 0, 0));
        voltarBtn.setText("VOLTAR");
        voltarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                voltarBtnActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        modeloLabel.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        modeloLabel.setForeground(new java.awt.Color(255, 255, 255));
        modeloLabel.setText("jLabel1");

        marcaLabel.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        marcaLabel.setForeground(new java.awt.Color(255, 255, 255));
        marcaLabel.setText("jLabel2");

        precoLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        precoLabel.setForeground(new java.awt.Color(255, 255, 255));
        precoLabel.setText("jLabel3");

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("COMPRAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        anoFabricacaoLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        anoFabricacaoLabel.setForeground(new java.awt.Color(255, 255, 255));
        anoFabricacaoLabel.setText("jLabel1");

        corLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        corLabel.setForeground(new java.awt.Color(255, 255, 255));
        corLabel.setText("jLabel1");

        placaLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        placaLabel.setForeground(new java.awt.Color(255, 255, 255));
        placaLabel.setText("jLabel1");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Ano:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Cor:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Placa:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(placaLabel))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(marcaLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(modeloLabel))
                    .addComponent(precoLabel)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(anoFabricacaoLabel))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(corLabel)))
                .addContainerGap(85, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(marcaLabel)
                    .addComponent(modeloLabel))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(anoFabricacaoLabel)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(corLabel)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(placaLabel)
                    .addComponent(jLabel3))
                .addGap(36, 36, 36)
                .addComponent(precoLabel)
                .addGap(40, 40, 40)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(212, Short.MAX_VALUE))
        );

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/titulo.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(voltarBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(veiculoLabel)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(voltarBtn)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(veiculoLabel)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void voltarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltarBtnActionPerformed
        TelaAtendimento.trocaPainel("compra", null);
    }//GEN-LAST:event_voltarBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int op = JOptionPane.showConfirmDialog(this, "Você deseja prosseguir com a compra?");

        if (op == JOptionPane.YES_OPTION) {
            FormasPagamento dados = new FormasPagamento(cliente, veiculoAtual);
            dados.preencheDadosVeiculo(veiculoAtual);
            FormasPagamento pagamento = new FormasPagamento(cliente, veiculoAtual);
            TelaAtendimento.trocaPainel("pagamento", pagamento);
        }
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel anoFabricacaoLabel;
    private javax.swing.JLabel corLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel marcaLabel;
    private javax.swing.JLabel modeloLabel;
    private javax.swing.JLabel placaLabel;
    private javax.swing.JLabel precoLabel;
    private javax.swing.JLabel veiculoLabel;
    private javax.swing.JButton voltarBtn;
    // End of variables declaration//GEN-END:variables
}
