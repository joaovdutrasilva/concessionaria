package Servicos;

import Model.Cliente;
import Conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ServicoCliente {

    public List<Cliente> consultarCliente() {

        try {
            java.util.List<Cliente> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarJBT.cliente";
            PreparedStatement consulta = c.prepareStatement(sql);
            ResultSet resultado = consulta.executeQuery();

            while (resultado.next()) {
                Cliente atual = new Cliente(resultado.getString("nome"), resultado.getString("cpf"),
                        resultado.getString("endereco"), resultado.getString("email"), resultado.getString("telefone"));
                retorno.add(atual);
                System.out.println(atual);
            }
            c.close();
            return retorno;
        } catch (SQLException ex) {
            Logger.getLogger(ServicoCliente.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Erro: " + ex.getMessage());
            return null;
        }
    }

    public void gravarCliente(Cliente dados) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "INSERT INTO interdisciplinarJBT.cliente(nome, cpf, endereco, email, telefone)"
                    + " VALUES (?,?,?,?,?)";
            PreparedStatement insercao = c.prepareStatement(sql);
            insercao.setString(1, dados.getNome());
            insercao.setString(2, dados.getCpf());
            insercao.setString(3, dados.getEndereco());
            insercao.setString(4, dados.getEmail());
            insercao.setString(5, dados.getTelefone());
            insercao.executeQuery();
            c.close();
        } catch (SQLException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }
}
