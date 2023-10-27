package View;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.util.Hashtable;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class framePrincipal extends javax.swing.JFrame {
    
    private static JScrollPane painelRolagem;
    private static JPanel painelTroca;
    private static CardLayout guardaPaineis;
    private static Hashtable<String, JPanel> historicoPainel;

    public framePrincipal() {
        initComponents();
        configuraPainel();
        trocaPainel("cadastrar", new Cadastro());
        trocaPainel("muda senha", new MudaSenha());
        trocaPainel("tela inicial", new TelaInicial());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 980, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void configuraPainel() {
        this.setLayout(new BorderLayout());
        
        historicoPainel = new Hashtable<>();
        guardaPaineis = new CardLayout();
        painelRolagem = new JScrollPane();
        painelTroca = new JPanel(guardaPaineis);
        
        this.add(this.painelRolagem);
        
        painelRolagem.setViewportView(this.painelTroca);
    }
    
    public static void trocaPainel(String nome, JPanel novoPainel) {
        if(!historicoPainel.containsKey(nome) && novoPainel != null) {
            
            painelTroca.add(novoPainel, nome);
            guardaPaineis.show(painelTroca, nome);
            painelTroca.setPreferredSize(novoPainel.getPreferredSize());
            historicoPainel.put(nome, novoPainel);
            
        } else {
            guardaPaineis.show(painelTroca, nome);
            painelTroca.setPreferredSize(historicoPainel.get(nome).getPreferredSize());
        }
    }
    
    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(framePrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(framePrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(framePrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(framePrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new framePrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
