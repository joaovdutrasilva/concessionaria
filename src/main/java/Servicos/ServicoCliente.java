package Servicos;

import Model.Cliente;
import Conexao.Conexao;
import Model.Imagem;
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

    public void atualizaCliente(Cliente dados) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "UPDATE interdisciplinarJBT.cliente SET nome = '" + dados.getNome() + "',"
                    + "endereco = '" + dados.getEndereco() + "',"
                    + "email = '" + dados.getEmail() + "',"
                    + "telefone = '" + dados.getTelefone() + "' "
                    + "WHERE cpf = '" + dados.getCpf() + "'";

            PreparedStatement insercao = c.prepareStatement(sql);
            insercao.executeQuery();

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

    public Cliente buscaCliente(String email) {

        try {
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarJBT.cliente WHERE email = '" + email + "'";
            PreparedStatement verifica = c.prepareStatement(sql);

            ResultSet resultado = verifica.executeQuery();

            resultado.next();

            Cliente cliente = new Cliente(
                    resultado.getString("nome"),
                    resultado.getString("cpf"),
                    resultado.getString("endereco"),
                    resultado.getString("email"),
                    resultado.getString("telefone"),
                    resultado.getString("senha"));
            return cliente;

        } catch (SQLException ex) {
            System.out.println("erro ao buscar cliente");
            ex.printStackTrace();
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

    public void cadastrarImagem(Imagem imagemByte, String endereco, String email) {
        try {
            Connection c = Conexao.obeterConexao();
            String slq = "UPDATE interdisciplinarjbt.cliente SET imagem = '" + imagemByte + "' WHERE email = '" + email + "'";

            PreparedStatement trans = c.prepareStatement(slq);
            trans.executeQuery();
            
        } catch (SQLException ex) {
            System.err.println("Erro ao cadastrar imagem: ");
            ex.printStackTrace();
        }
    }

    public Imagem consultarImagem(String email) {
        try {
            Connection c = Conexao.obeterConexao();
            String slq = "SELECT imagem FROM interdisciplinarjbt.cliente WHERE email = '" + email + "'";

            PreparedStatement trans = c.prepareStatement(slq);

            ResultSet resultado = trans.executeQuery();
            resultado.next();

            Imagem imagem = new Imagem(resultado.getBytes("imagem"));
            return imagem;

        } catch (SQLException ex) {
            System.err.println("Erro ao consultar imagem: " + ex);
            return null;
        }
    }

    public void deletaImagem(String email) {
        try {
            Connection c = Conexao.obeterConexao();
            String slq = "UPDATE interdisciplinarjbt.cliente SET imagem = null WHERE email = '" + email + "'";

            PreparedStatement trans = c.prepareStatement(slq);
            trans.executeQuery();

        } catch (SQLException ex) {
            System.err.println("Erro ao deletar imagem: ");
            ex.printStackTrace();
        }
    }
}
