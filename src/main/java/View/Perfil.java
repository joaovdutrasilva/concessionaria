package View;

import Model.Cliente;
import Model.Imagem;
import Servicos.ServicoCliente;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Perfil extends javax.swing.JPanel {

    public Perfil() {
        initComponents();
        Icon perfil = new ImageIcon("src\\main\\resources\\perfil.png");
        perfilLabel.setIcon(perfil);
    }
    

    public void preencheDados(Cliente cliente) {

        nomeLabel.setText("Nome: " + cliente.getNome());
        cpfClienteTxt.setText(cliente.getCpf());
        endereecoClienteTxt.setText(cliente.getEndereco());
        emailClienteTxt.setText(cliente.getEmail());
        telefoneClienteTxt.setText(cliente.getTelefone());
    }

    public void adicionarImagemDoBanco() {
        ServicoCliente servicos = new ServicoCliente();
        Imagem imagemBanco = servicos.consultarImagem(emailClienteTxt.getText());

        if (imagemBanco != null) {
            ByteArrayInputStream bites = new ByteArrayInputStream(imagemBanco.getImagemByte());
            try {
                BufferedImage img = ImageIO.read(bites);
                ImageIcon imgConvertida = new ImageIcon(img.getScaledInstance(100, 100, Image.SCALE_SMOOTH));

                //labelperfil.setIcon(new ImageIcon(imgConvertida));
                perfilLabel.setIcon(imgConvertida);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

    }
    
    public byte[] converterImagemParaByte(File file) throws FileNotFoundException {
        FileInputStream fis = new FileInputStream(file);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] buf = new byte[1024];
        try {
            for (int readNum; (readNum = fis.read(buf)) != -1;) {
                bos.write(buf, 0, readNum);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        byte[] bytes = bos.toByteArray();

        return bytes;
    }

    public void cadastrarImagem(ServicoCliente sc, Imagem imgembyte, String endereco, File arquivo) {

        sc.cadastrarImagem(imgembyte, endereco, emailClienteTxt.getText());

        BufferedImage img = null;
        try {
            img = ImageIO.read(arquivo);
            Image imgFinal = img.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            perfilLabel.setIcon(new ImageIcon(imgFinal));
        } catch (IOException ex) {
            
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jEditorPane1 = new javax.swing.JEditorPane();
        jLabel6 = new javax.swing.JLabel();
        nometxt = new javax.swing.JTextField();
        enderecotxt = new javax.swing.JTextField();
        emailtxt = new javax.swing.JTextField();
        telefonetxt = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        atualizarBtn = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        perfilLabel = new javax.swing.JLabel();
        nomeLabel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cpfClienteTxt = new javax.swing.JTextField();
        emailClienteTxt = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        endereecoClienteTxt = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        telefoneClienteTxt = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        jScrollPane1.setViewportView(jEditorPane1);

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(968, 543));
        setLayout(null);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(153, 0, 0));
        jLabel6.setText("Telefone:");
        add(jLabel6);
        jLabel6.setBounds(50, 290, 54, 20);

        nometxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nometxtActionPerformed(evt);
            }
        });
        add(nometxt);
        nometxt.setBounds(140, 370, 270, 22);
        add(enderecotxt);
        enderecotxt.setBounds(140, 330, 270, 22);
        add(emailtxt);
        emailtxt.setBounds(140, 410, 270, 22);
        add(telefonetxt);
        telefonetxt.setBounds(140, 290, 270, 22);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 0, 0));
        jLabel5.setText("Nome:");
        add(jLabel5);
        jLabel5.setBounds(50, 370, 40, 20);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(153, 0, 0));
        jLabel7.setText("Endereço:");
        add(jLabel7);
        jLabel7.setBounds(50, 330, 59, 20);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(153, 0, 0));
        jLabel9.setText("E-mail:");
        add(jLabel9);
        jLabel9.setBounds(50, 410, 41, 20);

        atualizarBtn.setBackground(new java.awt.Color(255, 255, 255));
        atualizarBtn.setForeground(new java.awt.Color(0, 0, 0));
        atualizarBtn.setText("ATUALIZAR");
        atualizarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                atualizarBtnActionPerformed(evt);
            }
        });
        add(atualizarBtn);
        atualizarBtn.setBounds(830, 460, 130, 23);

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("SAIR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        add(jButton1);
        jButton1.setBounds(690, 460, 130, 23);

        perfilLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Perfil.png"))); // NOI18N
        perfilLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                perfilLabelMouseClicked(evt);
            }
        });
        add(perfilLabel);
        perfilLabel.setBounds(860, 10, 110, 110);

        nomeLabel.setBackground(new java.awt.Color(0, 0, 0));
        nomeLabel.setFont(new java.awt.Font("Source Serif Pro Light", 1, 18)); // NOI18N
        nomeLabel.setForeground(new java.awt.Color(0, 0, 0));
        nomeLabel.setText("Nome:");
        add(nomeLabel);
        nomeLabel.setBounds(530, 120, 145, 20);

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(153, 0, 0));
        jLabel3.setText("CPF:");
        add(jLabel3);
        jLabel3.setBounds(540, 190, 160, 20);

        cpfClienteTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cpfClienteTxt.setEnabled(false);
        add(cpfClienteTxt);
        cpfClienteTxt.setBounds(610, 190, 350, 26);

        emailClienteTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        emailClienteTxt.setEnabled(false);
        add(emailClienteTxt);
        emailClienteTxt.setBounds(610, 270, 350, 26);

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(153, 0, 0));
        jLabel11.setText("E-mail:");
        add(jLabel11);
        jLabel11.setBounds(540, 270, 170, 20);

        jLabel10.setBackground(new java.awt.Color(0, 0, 0));
        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(153, 0, 0));
        jLabel10.setText("Endereço:");
        add(jLabel10);
        jLabel10.setBounds(540, 230, 190, 20);

        endereecoClienteTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        endereecoClienteTxt.setEnabled(false);
        add(endereecoClienteTxt);
        endereecoClienteTxt.setBounds(610, 230, 350, 26);

        jLabel12.setBackground(new java.awt.Color(0, 0, 0));
        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(153, 0, 0));
        jLabel12.setText("Telefone:");
        add(jLabel12);
        jLabel12.setBounds(540, 310, 180, 20);

        telefoneClienteTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        telefoneClienteTxt.setEnabled(false);
        add(telefoneClienteTxt);
        telefoneClienteTxt.setBounds(610, 310, 350, 26);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fundo(1).png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1100, 600);
    }// </editor-fold>//GEN-END:initComponents

    private void atualizarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_atualizarBtnActionPerformed
        if (nometxt.getText().isEmpty()) {
            nometxt.setText(nomeLabel.getText());
        }

        if (enderecotxt.getText().isEmpty()) {
            enderecotxt.setText(endereecoClienteTxt.getText());
        }

        if (emailtxt.getText().isEmpty()) {
            emailtxt.setText(emailClienteTxt.getText());
        }

        if (telefonetxt.getText().isEmpty()) {
            telefonetxt.setText(telefoneClienteTxt.getText());
        }

        Cliente cliente = new Cliente(nometxt.getText(),
                cpfClienteTxt.getText(), enderecotxt.getText(),
                emailtxt.getText(), telefonetxt.getText(),
                null);

        ServicoCliente servico = new ServicoCliente();
        servico.atualizaCliente(cliente);
        preencheDados(cliente);

        nometxt.setText("");
        enderecotxt.setText("");
        emailtxt.setText("");
        telefonetxt.setText("");
    }//GEN-LAST:event_atualizarBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        TelaAtendimento.trocaPainel("compra", null);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void nometxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nometxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nometxtActionPerformed

    private void perfilLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_perfilLabelMouseClicked
        JFileChooser janela = new JFileChooser();
        janela.setFileFilter(new FileNameExtensionFilter("Tipos de Imagem", "PNG", "png", "JPG", "jpg", "JPEG", "jpeg"));

        int operacao = janela.showSaveDialog(janela);

        if (operacao == JFileChooser.APPROVE_OPTION) {
            try {

                //LIMITAR A ALGUNS DIRETÓRIOS PNJ JPEG JPG
                File arquivo = janela.getSelectedFile();
                String endereco = arquivo.getPath();

                byte[] byteImage = converterImagemParaByte(new File(endereco));

                Imagem imgemByte = new Imagem(byteImage);

                ServicoCliente sc = new ServicoCliente();
                Imagem retorno = sc.consultarImagem(emailClienteTxt.getText());
                if (retorno == null) {
                    cadastrarImagem(sc, imgemByte, endereco, arquivo);
                } else {
                    sc.deletaImagem(emailClienteTxt.getText());
                    cadastrarImagem(sc, imgemByte, endereco, arquivo);
                }

            } catch (FileNotFoundException ex) {
                System.out.println("erro de imagem" + ex);
            }
        }
    }//GEN-LAST:event_perfilLabelMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton atualizarBtn;
    private javax.swing.JTextField cpfClienteTxt;
    private javax.swing.JTextField emailClienteTxt;
    private javax.swing.JTextField emailtxt;
    private javax.swing.JTextField enderecotxt;
    private javax.swing.JTextField endereecoClienteTxt;
    private javax.swing.JButton jButton1;
    private javax.swing.JEditorPane jEditorPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel nomeLabel;
    private javax.swing.JTextField nometxt;
    private javax.swing.JLabel perfilLabel;
    private javax.swing.JTextField telefoneClienteTxt;
    private javax.swing.JTextField telefonetxt;
    // End of variables declaration//GEN-END:variables
}
