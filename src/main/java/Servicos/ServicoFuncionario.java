package Servicos;

import Conexao.Conexao;
import Model.Cliente;
import Model.Funcionario;
import Model.Imagem;
import Model.Veiculo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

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

    public ArrayList<Funcionario> mostraFuncionarios() {
        try {
            ArrayList<Funcionario> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.funcionario";
            PreparedStatement pesquisar = c.prepareStatement(sql);
            ResultSet resultado = pesquisar.executeQuery();
            while (resultado.next()) {
                Funcionario funcionario = new Funcionario();
                funcionario.setCargo(resultado.getString("cargo"));
                funcionario.setEmail(resultado.getString("email"));
                funcionario.setEndereco(resultado.getString("endereco"));
                funcionario.setNome(resultado.getString("nome"));
                funcionario.setSalario(resultado.getDouble("salario"));
                funcionario.setSenha(resultado.getString("senha"));
                retorno.add(funcionario);
            }
            c.close();
            return retorno;
        } catch (SQLException ex) {
            System.err.println("Erro ao pesquisar veiculo");
            return null;
        }
    }

    public void cadastrarImagem(Imagem imagemByte, String endereco, String email) {
        try {
            Connection c = Conexao.obeterConexao();
            String slq = "UPDATE interdisciplinarjbt.funcionario SET imagem = '" + imagemByte + "' WHERE email = '" + email + "'";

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
            String slq = "SELECT imagem FROM interdisciplinarjbt.funcionario WHERE email = '" + email + "'";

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
            String slq = "UPDATE interdisciplinarjbt.funcionario SET imagem = null WHERE email = '" + email + "'";

            PreparedStatement trans = c.prepareStatement(slq);
            trans.executeQuery();

        } catch (SQLException ex) {
            System.err.println("Erro ao deletar imagem: ");
            ex.printStackTrace();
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
                    resultado.getString("senha"),
                    resultado.getString("telefone"));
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
