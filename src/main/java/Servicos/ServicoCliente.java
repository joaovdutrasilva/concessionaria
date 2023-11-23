package Servicos;

import Model.Cliente;
import Conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ServicoCliente {

    public void gravarCliente(Cliente dados) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "INSERT INTO interdisciplinarJBT.cliente(nome, cpf, endereco, email, telefone, senha)"
                    + " VALUES (?,?,?,?,?,?)";
            PreparedStatement insercao = c.prepareStatement(sql);
            insercao.setString(1, dados.getNome());
            insercao.setString(2, dados.getCpf());
            insercao.setString(3, dados.getEndereco());
            insercao.setString(4, dados.getEmail());
            insercao.setString(5, dados.getTelefone());
            insercao.setString(6, dados.getSenha());
            insercao.executeQuery();
            c.close();
        } catch (SQLException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    public boolean verificaLogin(String email, String senha) {

        try {
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarJBT.cliente WHERE email = '" + email + "' AND senha = '" + senha + "'";
            PreparedStatement verifica = c.prepareStatement(sql);

            ResultSet resultado = verifica.executeQuery();

            if (resultado.next()) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException ex) {
            System.out.println("erro na verificação: " + ex.getMessage());
            return false;
        }
    }

    public Cliente buscaCliente(String email, String senha) {

        try {
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarJBT.cliente WHERE email = '" + email;
            PreparedStatement verifica = c.prepareStatement(sql);
            ResultSet resultado = verifica.executeQuery();

            Cliente cliente = new Cliente(resultado.getString("nome"), resultado.getString("cpf"), resultado.getString("enderco"),
                    resultado.getString("email"), resultado.getString("telefone"), resultado.getString("senha"));

            return cliente;
        } catch (SQLException ex) {
            System.err.println("Erro ao buscar Cliente");
            return null;
        }
    }

    public void mudaSenha(String email, String senha) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarJBT.cliente WHERE email = '" + email + "'";

            PreparedStatement verifica = c.prepareStatement(sql);

            ResultSet resultado = verifica.executeQuery();

            if (resultado.next()) {
                sql = "UPDATE interdisciplinarJBT.cliente SET senha = '" + senha + "' WHERE email = '" + email + "'";

                verifica = c.prepareStatement(sql);

                resultado = verifica.executeQuery();
            } else {

            }
        } catch (SQLException ex) {
            System.out.println("erro na verificação: " + ex.getMessage());
        }
    }
}
