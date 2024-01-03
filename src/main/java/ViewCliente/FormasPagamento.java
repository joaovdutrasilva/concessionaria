package ViewCliente;

import Model.Cliente;
import Model.Pagamento;
import Model.Veiculo;
import Servicos.ServicoVeiculos;
import Servicos.ServicoVenda;
import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.ButtonGroup;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class FormasPagamento extends javax.swing.JPanel {

    private ButtonGroup btnGroup;
    Cliente cliente;
    Veiculo veiculo;

    public FormasPagamento(Cliente cliente, Veiculo veiculo) {
        initComponents();
        btnGroup = new ButtonGroup();
        btnGroup.add(pixBtn);
        btnGroup.add(CartaoBtn);
        this.cliente = cliente;
        this.veiculo = veiculo;
        preencheDadosCliente(this.cliente);
        preencheDadosVeiculo(this.veiculo);

    }

    private void preencheDadosCliente(Cliente cliente) {
        compradorTxt.setText(cliente.getNome());
        cpfCompTxt.setText(cliente.getCpf());
    }

    public void preencheDadosVeiculo(Veiculo veiculo) {
        veiculoTxt.setText(veiculo.getModelo());
        valorTxt.setText(veiculo.getPreco() + "");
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
        confirmarBtn = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        compradorLbl = new javax.swing.JLabel();
        cpfCompLbl = new javax.swing.JLabel();
        veiculoLbl = new javax.swing.JLabel();
        valorLbl = new javax.swing.JLabel();
        compradorTxt = new javax.swing.JTextField();
        veiculoTxt = new javax.swing.JTextField();
        cpfCompTxt = new javax.swing.JTextField();
        valorTxt = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("CANCELAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Selecione a forma de pagamento:");

        pixBtn.setBackground(new java.awt.Color(255, 255, 255));
        pixBtn.setText("Pix");
        pixBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pixBtnActionPerformed(evt);
            }
        });

        CartaoBtn.setBackground(new java.awt.Color(255, 255, 255));
        CartaoBtn.setSelected(true);
        CartaoBtn.setText("Cartão de crédito");
        CartaoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CartaoBtnActionPerformed(evt);
            }
        });

        jLabel2.setBackground(new java.awt.Color(0, 0, 0));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("Dados da compra");

        nomePortTxt.setBackground(new java.awt.Color(255, 255, 255));
        nomePortTxt.setForeground(new java.awt.Color(0, 0, 0));
        nomePortTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nomePortTxtActionPerformed(evt);
            }
        });

        numeroTxt.setBackground(new java.awt.Color(255, 255, 255));
        numeroTxt.setForeground(new java.awt.Color(0, 0, 0));

        agenciaTxt.setBackground(new java.awt.Color(255, 255, 255));
        agenciaTxt.setForeground(new java.awt.Color(0, 0, 0));

        dataValidadeTxt.setBackground(new java.awt.Color(255, 255, 255));
        dataValidadeTxt.setForeground(new java.awt.Color(0, 0, 0));
        try {
            dataValidadeTxt.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        dataValidadeTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dataValidadeTxtActionPerformed(evt);
            }
        });

        NomeLbl.setBackground(new java.awt.Color(0, 0, 0));
        NomeLbl.setText("Nome");

        AgenciaLbl.setBackground(new java.awt.Color(0, 0, 0));
        AgenciaLbl.setText("Agência");

        NumeroLbl.setBackground(new java.awt.Color(0, 0, 0));
        NumeroLbl.setText("Número");

        dataValidadeLbl.setBackground(new java.awt.Color(0, 0, 0));
        dataValidadeLbl.setText("Data de validade");

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("PIX");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sla.png"))); // NOI18N

        confirmarBtn.setBackground(new java.awt.Color(255, 255, 255));
        confirmarBtn.setForeground(new java.awt.Color(0, 0, 0));
        confirmarBtn.setText("CONFIRMAR");
        confirmarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmarBtnActionPerformed(evt);
            }
        });

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/titulo.png"))); // NOI18N

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));
        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Dados do cartão de crédito");

        compradorLbl.setBackground(new java.awt.Color(0, 0, 0));
        compradorLbl.setText("Comprador");

        cpfCompLbl.setBackground(new java.awt.Color(0, 0, 0));
        cpfCompLbl.setText("CPF do comprador");

        veiculoLbl.setBackground(new java.awt.Color(0, 0, 0));
        veiculoLbl.setText("Veículo");

        valorLbl.setBackground(new java.awt.Color(0, 0, 0));
        valorLbl.setText("Valor");

        compradorTxt.setBackground(new java.awt.Color(153, 153, 153));
        compradorTxt.setForeground(new java.awt.Color(204, 204, 204));
        compradorTxt.setEnabled(false);
        compradorTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                compradorTxtActionPerformed(evt);
            }
        });

        veiculoTxt.setBackground(new java.awt.Color(153, 153, 153));
        veiculoTxt.setForeground(new java.awt.Color(204, 204, 204));
        veiculoTxt.setEnabled(false);
        veiculoTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                veiculoTxtActionPerformed(evt);
            }
        });

        cpfCompTxt.setBackground(new java.awt.Color(153, 153, 153));
        cpfCompTxt.setForeground(new java.awt.Color(204, 204, 204));
        cpfCompTxt.setEnabled(false);

        valorTxt.setBackground(new java.awt.Color(153, 153, 153));
        valorTxt.setForeground(new java.awt.Color(204, 204, 204));
        valorTxt.setEnabled(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(pixBtn)
                                .addComponent(jLabel1)
                                .addComponent(CartaoBtn))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addComponent(jLabel3))
                            .addComponent(jLabel4))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 152, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cpfCompLbl)
                            .addComponent(veiculoLbl)
                            .addComponent(compradorLbl)
                            .addComponent(valorLbl))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(veiculoTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                                        .addComponent(cpfCompTxt, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(compradorTxt))
                                    .addGap(35, 35, 35)))
                            .addComponent(valorTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(numeroTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(NumeroLbl)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(NomeLbl)
                                        .addComponent(AgenciaLbl)))
                                .addGap(58, 58, 58)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(nomePortTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(agenciaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(dataValidadeLbl)
                            .addGap(18, 18, 18)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(confirmarBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(dataValidadeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(95, 95, 95)
                        .addComponent(jLabel6))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(45, 45, 45)
                        .addComponent(jLabel1)
                        .addGap(17, 17, 17)
                        .addComponent(pixBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(CartaoBtn)
                        .addGap(49, 49, 49))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nomePortTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NomeLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(agenciaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(AgenciaLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(numeroTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NumeroLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(dataValidadeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dataValidadeLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(confirmarBtn)
                            .addComponent(jButton1))
                        .addGap(54, 54, 54)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(compradorTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(compradorLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cpfCompTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cpfCompLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(veiculoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(veiculoLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(valorLbl)
                            .addComponent(valorTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(20, Short.MAX_VALUE))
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
        framePrincipal frame = new framePrincipal();
        frame.setVisible(true);
        JFrame frameParent = (JFrame) SwingUtilities.getWindowAncestor(this);
        frameParent.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void nomePortTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nomePortTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nomePortTxtActionPerformed

    private void compradorTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_compradorTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_compradorTxtActionPerformed

    private void confirmarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmarBtnActionPerformed

        String agencia = agenciaTxt.getText();
        int quantAgencia = agencia.length();
        String num = numeroTxt.getText();
        int quantNum = num.length();

        if (pixBtn.isSelected()) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(new Date());
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String dataFormatada = sdf.format(cal.getTime());
            String nomeVeiculo = veiculo.getMarca() + " " + veiculo.getModelo() + " "
                    + veiculo.getAnoabricacao() + " " + veiculo.getCor() + " | Placa: " + veiculo.getPlaca();

            Pagamento dadosVenda = new Pagamento(dataFormatada, Double.valueOf(valorTxt.getText()),
                    "cartão", nomeVeiculo, cpfCompTxt.getText());
            ServicoVenda sVenda = new ServicoVenda();
            sVenda.gravarVenda(dadosVenda);
            ServicoVeiculos sv = new ServicoVeiculos();
            sv.deletarVeiculo(veiculo.getPlaca());

            JOptionPane.showMessageDialog(this, "Compra bem sucedida! Favor enviar o comprovante pelo nosso E-mail");
        } else if (!nomePortTxt.getText().isEmpty() && !agenciaTxt.getText().isEmpty() && !numeroTxt.getText().isEmpty() && !dataValidadeTxt.getText().isEmpty()) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            try {
                Date data = sdf.parse(dataValidadeTxt.getText());
                Calendar cal = Calendar.getInstance();
                cal.setTime(data);
                int ano = cal.get(Calendar.YEAR);
                int mes = cal.get(Calendar.MONTH);
                int dia = cal.get(Calendar.DAY_OF_MONTH);
                cal.setTime(new Date());
                int anoAtual = cal.get(Calendar.YEAR);
                int mesAtual = cal.get(Calendar.MONTH);
                int diaAtual = cal.get(Calendar.DAY_OF_MONTH);

                if (ano >= anoAtual && mes >= mesAtual && dia >= diaAtual) {
                    //nao esta vencido
                    if (quantAgencia == 3 && (quantNum == 13 || quantNum == 16)) {

                        cal.setTime(new Date());
                        String dataFormatada = sdf.format(cal.getTime());
                        String nomeVeiculo = veiculo.getMarca() + " " + veiculo.getModelo() + " "
                                + veiculo.getAnoabricacao() + " " + veiculo.getCor() + " | Placa: " + veiculo.getPlaca();

                        Pagamento dadosVenda = new Pagamento(dataFormatada, Double.valueOf(valorTxt.getText()),
                                "cartão", veiculoTxt.getText(), cpfCompTxt.getText());

                        ServicoVenda sVenda = new ServicoVenda();
                        sVenda.gravarVenda(dadosVenda);
                        ServicoVeiculos sv = new ServicoVeiculos();
                        sv.deletarVeiculo(veiculo.getPlaca());

                        JOptionPane.showMessageDialog(this, "Compra bem sucedida!");
                    } else {
                        System.err.println("erro nas informações");
                    }
                } else {
                    System.err.println("cartão vencido");
                }
            } catch (ParseException ex) {
                ex.printStackTrace();
                System.err.println("erro na data");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Informações do pagamento incompleto!");
        }
    }//GEN-LAST:event_confirmarBtnActionPerformed

    private void dataValidadeTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dataValidadeTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dataValidadeTxtActionPerformed

    private void veiculoTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_veiculoTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_veiculoTxtActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AgenciaLbl;
    private javax.swing.JRadioButton CartaoBtn;
    private javax.swing.JLabel NomeLbl;
    private javax.swing.JLabel NumeroLbl;
    private javax.swing.JTextField agenciaTxt;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel compradorLbl;
    private javax.swing.JTextField compradorTxt;
    private javax.swing.JButton confirmarBtn;
    private javax.swing.JLabel cpfCompLbl;
    private javax.swing.JTextField cpfCompTxt;
    private javax.swing.JLabel dataValidadeLbl;
    private javax.swing.JFormattedTextField dataValidadeTxt;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField nomePortTxt;
    private javax.swing.JTextField numeroTxt;
    private javax.swing.JRadioButton pixBtn;
    private javax.swing.JLabel valorLbl;
    private javax.swing.JTextField valorTxt;
    private javax.swing.JLabel veiculoLbl;
    private javax.swing.JTextField veiculoTxt;
    // End of variables declaration//GEN-END:variables
}
