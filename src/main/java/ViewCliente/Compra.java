package ViewCliente;

import Model.Cliente;
import Model.Veiculo;
import Servicos.ServicoVeiculos;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.DefaultListModel;

public class Compra extends javax.swing.JPanel {

    Cliente cliente;
    
    public Compra(Cliente cliente) {
        initComponents();
        anuciarCarros();
        this.cliente = cliente;
    }

    Vector<String> filtroCarros = new Vector<>();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pesquisarTxt = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        anoMinimoTxt = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        anoMaximoTxt = new javax.swing.JTextField();
        volksCheck = new javax.swing.JCheckBox();
        bmwCheck = new javax.swing.JCheckBox();
        AudiCheck = new javax.swing.JCheckBox();
        mitsubishiCheck = new javax.swing.JCheckBox();
        hondaCheck = new javax.swing.JCheckBox();
        toyotaCheck = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        procurarBtn = new javax.swing.JButton();
        nissanCheck = new javax.swing.JCheckBox();
        mercedesCheck = new javax.swing.JCheckBox();
        fordCheck = new javax.swing.JCheckBox();
        chevroletCheck = new javax.swing.JCheckBox();
        ferrariCheck = new javax.swing.JCheckBox();
        dodgeCheck = new javax.swing.JCheckBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaCarros = new javax.swing.JList<>();

        setBackground(new java.awt.Color(255, 255, 255));

        pesquisarTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pesquisarTxt.setForeground(new java.awt.Color(204, 204, 204));
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pesquisarTxtMouseClicked(evt);
            }
        });
        pesquisarTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                pesquisarTxtKeyReleased(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        anoMinimoTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        anoMinimoTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                anoMinimoTxtMouseClicked(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Até:");

        anoMaximoTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        anoMaximoTxt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                anoMaximoTxtMouseClicked(evt);
            }
        });

        volksCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        volksCheck.setForeground(new java.awt.Color(255, 255, 255));
        volksCheck.setText("Volkswgem");
        volksCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volksCheckActionPerformed(evt);
            }
        });

        bmwCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        bmwCheck.setForeground(new java.awt.Color(255, 255, 255));
        bmwCheck.setText("BMW");
        bmwCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bmwCheckActionPerformed(evt);
            }
        });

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
        mitsubishiCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mitsubishiCheckActionPerformed(evt);
            }
        });

        hondaCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        hondaCheck.setForeground(new java.awt.Color(255, 255, 255));
        hondaCheck.setText("Honda");
        hondaCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hondaCheckActionPerformed(evt);
            }
        });

        toyotaCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        toyotaCheck.setForeground(new java.awt.Color(255, 255, 255));
        toyotaCheck.setText("Toyota");
        toyotaCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                toyotaCheckActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Marca");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Ano");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("De:");

        procurarBtn.setBackground(new java.awt.Color(255, 255, 255));
        procurarBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        procurarBtn.setForeground(new java.awt.Color(0, 0, 0));
        procurarBtn.setText("Procurar");
        procurarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                procurarBtnActionPerformed(evt);
            }
        });

        nissanCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nissanCheck.setForeground(new java.awt.Color(255, 255, 255));
        nissanCheck.setText("Nissan");
        nissanCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nissanCheckActionPerformed(evt);
            }
        });

        mercedesCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        mercedesCheck.setForeground(new java.awt.Color(255, 255, 255));
        mercedesCheck.setText("Mercedes-Benz");
        mercedesCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mercedesCheckActionPerformed(evt);
            }
        });

        fordCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        fordCheck.setForeground(new java.awt.Color(255, 255, 255));
        fordCheck.setText("Ford");
        fordCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fordCheckActionPerformed(evt);
            }
        });

        chevroletCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        chevroletCheck.setForeground(new java.awt.Color(255, 255, 255));
        chevroletCheck.setText("Chevrolet");
        chevroletCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chevroletCheckActionPerformed(evt);
            }
        });

        ferrariCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        ferrariCheck.setForeground(new java.awt.Color(255, 255, 255));
        ferrariCheck.setText("Ferrari");
        ferrariCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ferrariCheckActionPerformed(evt);
            }
        });

        dodgeCheck.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        dodgeCheck.setForeground(new java.awt.Color(255, 255, 255));
        dodgeCheck.setText("Dodge");
        dodgeCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dodgeCheckActionPerformed(evt);
            }
        });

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
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(bmwCheck)
                            .addComponent(hondaCheck)
                            .addComponent(volksCheck)
                            .addComponent(AudiCheck)
                            .addComponent(mitsubishiCheck)
                            .addComponent(toyotaCheck)
                            .addComponent(mercedesCheck)
                            .addComponent(fordCheck)
                            .addComponent(nissanCheck))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3)
                                .addComponent(anoMinimoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel4)
                                .addComponent(anoMaximoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(procurarBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(chevroletCheck)
                            .addComponent(ferrariCheck)
                            .addComponent(dodgeCheck))
                        .addGap(0, 0, Short.MAX_VALUE))))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(anoMinimoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(anoMaximoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(7, 7, 7)
                        .addComponent(procurarBtn))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(AudiCheck)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bmwCheck)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(mitsubishiCheck)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(hondaCheck)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(toyotaCheck)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nissanCheck)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(mercedesCheck)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(fordCheck)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chevroletCheck)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ferrariCheck)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dodgeCheck)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        listaCarros.setBackground(new java.awt.Color(51, 51, 51));
        listaCarros.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listaCarros.setForeground(new java.awt.Color(255, 255, 255));
        listaCarros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                selecionaVeiculo(evt);
            }
        });
        jScrollPane1.setViewportView(listaCarros);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 698, Short.MAX_VALUE)
                    .addComponent(pesquisarTxt))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pesquisarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 479, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(51, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void pesquisarTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pesquisarTxtMouseClicked
        pesquisarTxt.setText("");
        pesquisarTxt.setForeground(Color.BLACK);
    }//GEN-LAST:event_pesquisarTxtMouseClicked

    private void AudiCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AudiCheckActionPerformed
        if (AudiCheck.isSelected()) {
            filtroCarros.add("Audi");
        } else {
            filtroCarros.remove("Audi");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_AudiCheckActionPerformed

    private void procurarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_procurarBtnActionPerformed
        ServicoVeiculos servico = new ServicoVeiculos();
        if (anoMaximoTxt.getText().isEmpty()) {
            anoMaximoTxt.setText("9999");
        }
        if (anoMinimoTxt.getText().isEmpty()) {
            anoMinimoTxt.setText("0");
        }
        if (filtroCarros.isEmpty() && anoMinimoTxt.getText().isEmpty() && anoMaximoTxt.getText().isEmpty()) {
            anuciarCarros();
        } else {
            ArrayList<Veiculo> veiculos = servico.filtraVeiculo(filtroCarros, anoMinimoTxt.getText(), anoMaximoTxt.getText());
            DefaultListModel<Veiculo> listaVeiculos = new DefaultListModel();
            listaCarros.setModel(listaVeiculos);
            for (int i = 0; i < veiculos.size(); i++) {
                listaVeiculos.addElement(veiculos.get(i));
            }
        }
        anoMaximoTxt.setText("");
        anoMinimoTxt.setText("");
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_procurarBtnActionPerformed

    private void volksCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volksCheckActionPerformed
        if (volksCheck.isSelected()) {
            filtroCarros.add("Volkswagem");
        } else {
            filtroCarros.remove("Volkswagem");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_volksCheckActionPerformed

    private void bmwCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bmwCheckActionPerformed
        if (bmwCheck.isSelected()) {
            filtroCarros.add("BMW");
        } else {
            filtroCarros.remove("BMW");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_bmwCheckActionPerformed

    private void mitsubishiCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mitsubishiCheckActionPerformed
        if (mitsubishiCheck.isSelected()) {
            filtroCarros.add("Mitsubishi");
        } else {
            filtroCarros.remove("Mitsubishi");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_mitsubishiCheckActionPerformed

    private void hondaCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hondaCheckActionPerformed
        if (hondaCheck.isSelected()) {
            filtroCarros.add("Honda");
        } else {
            filtroCarros.remove("Honda");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_hondaCheckActionPerformed

    private void toyotaCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_toyotaCheckActionPerformed
        if (toyotaCheck.isSelected()) {
            filtroCarros.add("Toyota");
        } else {
            filtroCarros.remove("Toyota");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_toyotaCheckActionPerformed

    private void pesquisarTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pesquisarTxtKeyReleased
        ServicoVeiculos servico = new ServicoVeiculos();

        //String nomeCarro = pesquisarTxt.getText().toUpperCase().substring(0,2) + pesquisarTxt.getText().substring(1);
        ArrayList<Veiculo> veiculos = servico.buscaVeiculo(pesquisarTxt.getText());
        DefaultListModel<Veiculo> listaVeiculos = new DefaultListModel();
        listaCarros.setModel(listaVeiculos);
        for (int i = 0; i < veiculos.size(); i++) {
            listaVeiculos.addElement(veiculos.get(i));
        }
    }//GEN-LAST:event_pesquisarTxtKeyReleased

    private void nissanCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nissanCheckActionPerformed
        if (nissanCheck.isSelected()) {
            filtroCarros.add("Nissan");
        } else {
            filtroCarros.remove("Nissan");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_nissanCheckActionPerformed

    private void selecionaVeiculo(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_selecionaVeiculo
        VisualizarVeiculo telaVeiculo = new VisualizarVeiculo(cliente, listaCarros.getSelectedValue());
        TelaAtendimento.removePainel("visualizar");
        TelaAtendimento.trocaPainel("visualizar", telaVeiculo);
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_selecionaVeiculo

    private void mercedesCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mercedesCheckActionPerformed
        if (mercedesCheck.isSelected()) {
            filtroCarros.add("Mercedes-Benz");
        } else {
            filtroCarros.remove("Mercedes-Benz");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_mercedesCheckActionPerformed

    private void fordCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fordCheckActionPerformed
        if (fordCheck.isSelected()) {
            filtroCarros.add("Ford");
        } else {
            filtroCarros.remove("Ford");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_fordCheckActionPerformed

    private void chevroletCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chevroletCheckActionPerformed
        if (chevroletCheck.isSelected()) {
            filtroCarros.add("Chevrolet");
        } else {
            filtroCarros.remove("Chevrolet");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_chevroletCheckActionPerformed

    private void ferrariCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ferrariCheckActionPerformed
        if (ferrariCheck.isSelected()) {
            filtroCarros.add("Ferrari");
        } else {
            filtroCarros.remove("Ferrari");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_ferrariCheckActionPerformed

    private void dodgeCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dodgeCheckActionPerformed
        if (dodgeCheck.isSelected()) {
            filtroCarros.add("Dodge");
        } else {
            filtroCarros.remove("Dodge");
        }
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_dodgeCheckActionPerformed

    private void anoMinimoTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_anoMinimoTxtMouseClicked
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_anoMinimoTxtMouseClicked

    private void anoMaximoTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_anoMaximoTxtMouseClicked
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_anoMaximoTxtMouseClicked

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
    private javax.swing.JTextField anoMaximoTxt;
    private javax.swing.JTextField anoMinimoTxt;
    private javax.swing.JCheckBox bmwCheck;
    private javax.swing.JCheckBox chevroletCheck;
    private javax.swing.JCheckBox dodgeCheck;
    private javax.swing.JCheckBox ferrariCheck;
    private javax.swing.JCheckBox fordCheck;
    private javax.swing.JCheckBox hondaCheck;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<Veiculo> listaCarros;
    private javax.swing.JCheckBox mercedesCheck;
    private javax.swing.JCheckBox mitsubishiCheck;
    private javax.swing.JCheckBox nissanCheck;
    private javax.swing.JTextField pesquisarTxt;
    private javax.swing.JButton procurarBtn;
    private javax.swing.JCheckBox toyotaCheck;
    private javax.swing.JCheckBox volksCheck;
    // End of variables declaration//GEN-END:variables
}
