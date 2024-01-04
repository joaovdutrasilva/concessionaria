
package ViewCliente;

import Model.Cliente;
import Model.Motocicleta;
import Servicos.ServicoMotocicletas;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.DefaultListModel;


public class CompraMotocicletas extends javax.swing.JPanel {

    Cliente cliente;
    
    public CompraMotocicletas(Cliente cliente) {
        initComponents();
        this.cliente = cliente;
        anuciarMotos();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaMotos = new javax.swing.JList<>();
        pesquisarTxt = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/titulo.png"))); // NOI18N

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/repsol.png"))); // NOI18N

        listaMotos.setBackground(new java.awt.Color(51, 51, 51));
        listaMotos.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listaMotos.setForeground(new java.awt.Color(255, 255, 255));
        listaMotos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listaMotosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(listaMotos);

        pesquisarTxt.setBackground(new java.awt.Color(255, 255, 255));
        pesquisarTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pesquisarTxt.setForeground(new java.awt.Color(204, 204, 204));
        pesquisarTxt.setText("Pesquisar...");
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 654, Short.MAX_VALUE)
                    .addComponent(pesquisarTxt))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pesquisarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 51, 51)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(82, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void pesquisarTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pesquisarTxtKeyReleased
        ServicoMotocicletas servico = new ServicoMotocicletas();

        //String nomeCarro = pesquisarTxt.getText().toUpperCase().substring(0,2) + pesquisarTxt.getText().substring(1);
        ArrayList<Motocicleta> moto = servico.buscaMotocicleta(pesquisarTxt.getText());
        DefaultListModel<Motocicleta> listaMoto = new DefaultListModel();
        listaMotos.setModel(listaMoto);
        for (int i = 0; i < moto.size(); i++) {
            listaMoto.addElement(moto.get(i));
        }
    }//GEN-LAST:event_pesquisarTxtKeyReleased

    private void pesquisarTxtMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pesquisarTxtMouseClicked
        pesquisarTxt.setText("");
        pesquisarTxt.setForeground(Color.BLACK);
    }//GEN-LAST:event_pesquisarTxtMouseClicked

    private void listaMotosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listaMotosMouseClicked
        VisualizarMotocicleta telaVeiculo = new VisualizarMotocicleta(cliente, listaMotos.getSelectedValue());
        TelaAtendimento.removePainel("visualizar moto");
        TelaAtendimento.trocaPainel("visualizar moto", telaVeiculo);
        pesquisarTxt.setText("Pesquisar");
        pesquisarTxt.setForeground(Color.GRAY);
    }//GEN-LAST:event_listaMotosMouseClicked

    private void anuciarMotos() {
        ServicoMotocicletas servico = new ServicoMotocicletas();
        ArrayList<Motocicleta> motos = servico.mostraMotocicletas();
        DefaultListModel<Motocicleta> listaVeiculos = new DefaultListModel();
        listaMotos.setModel(listaVeiculos);
        for (int i = 0; i < motos.size(); i++) {
            listaVeiculos.addElement(motos.get(i));
        }
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<Motocicleta> listaMotos;
    private javax.swing.JTextField pesquisarTxt;
    // End of variables declaration//GEN-END:variables
}
