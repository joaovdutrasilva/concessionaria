package Servicos;

import Conexao.Conexao;
import Model.Cliente;
import Model.Funcionario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ServicoFuncionario {

    public void gravarFuncionario(Funcionario dados) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "INSERT INTO interdisciplinarJBT.funcionario(nome, cpf, cargo, salario, email, endereco, senha)"
                    + " VALUES (?,?,?,?,?,?,?)";
            PreparedStatement insercao = c.prepareStatement(sql);
            insercao.setString(1, dados.getNome());
            insercao.setString(2, dados.getCpf());
            insercao.setString(3, dados.getCargo());
            insercao.setDouble(4, dados.getSalario());
            insercao.setString(5, dados.getEmail());
            insercao.setString(6, dados.getEndereco());
            insercao.setString(7, dados.getSenha());
            insercao.executeQuery();
            c.close();
        } catch (SQLException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    public void atualizaFuncionario(Funcionario dados) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "UPDATE interdisciplinarJBT.funcionario SET nome = '" + dados.getNome() + "',"
                    + "endereco = '" + dados.getEndereco() + "',"
                    + "email = '" + dados.getEmail() + "',"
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
            String sql = "SELECT * FROM interdisciplinarJBT.funcionario WHERE email = '" + email + "' AND senha = '" + senha + "'";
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

    public Funcionario buscaFuncionario(String email) {

        try {
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarJBT.funcionario WHERE email = '" + email + "'";
            PreparedStatement verifica = c.prepareStatement(sql);

            ResultSet resultado = verifica.executeQuery();

            resultado.next();

            Funcionario funcionario = new Funcionario(
                    resultado.getString("nome"),
                    resultado.getString("cpf"),
                    resultado.getString("cargo"),
                    resultado.getDouble("salario"),
                    resultado.getString("email"),
                    resultado.getString("endereco"),
                    resultado.getString("senha"));
            return funcionario;

        } catch (SQLException ex) {
            System.out.println("erro ao buscar cliente");
            ex.printStackTrace();
            return null;
        }

    }

    public void mudaSenha(String email, String senha) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarJBT.funcionario WHERE email = '" + email + "'";

            PreparedStatement verifica = c.prepareStatement(sql);

            ResultSet resultado = verifica.executeQuery();

            if (resultado.next()) {
                sql = "UPDATE interdisciplinarJBT.funcionario SET senha = '" + senha + "' WHERE email = '" + email + "'";

                verifica = c.prepareStatement(sql);

                resultado = verifica.executeQuery();
            } else {

            }
        } catch (SQLException ex) {
            System.out.println("erro na verificação: " + ex.getMessage());
        }
    }
}
