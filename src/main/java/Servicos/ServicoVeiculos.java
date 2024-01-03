package Servicos;

import Conexao.Conexao;
import Model.Veiculo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ServicoVeiculos {

    public ArrayList<Veiculo> filtraVeiculo(Vector<String> filtro, String anoMin, String anoMax) {
        try {
            ArrayList<Veiculo> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.veiculo WHERE "
                    + "anofabricacao >= " + anoMin + " AND anofabricacao <= " + anoMax;
            if (!filtro.isEmpty()) {
                sql += " AND (marca ='";
                for (int i = 0; i < filtro.size(); i++) {
                    if (filtro.size() - 1 != i) {
                        sql += filtro.get(i) + "' OR marca='";
                    } else {
                        sql += filtro.get(i) + "')";
                    }
                }
            }
            PreparedStatement pesquisar = c.prepareStatement(sql);
            ResultSet resultado = pesquisar.executeQuery();
            while (resultado.next()) {
                Veiculo veiculo = new Veiculo();
                veiculo.setMarca(resultado.getString("marca"));
                veiculo.setModelo(resultado.getString("modelo"));
                veiculo.setAnoabricacao(resultado.getInt("anofabricacao"));
                veiculo.setCor(resultado.getString("cor"));
                veiculo.setPlaca(resultado.getString("placa"));
                veiculo.setPreco(resultado.getDouble("preco"));
                retorno.add(veiculo);
            }
            c.close();
            return retorno;
        } catch (SQLException ex) {
            System.err.println("Erro ao pesquisar veiculo filtro");
            ex.printStackTrace();
            return null;
        }
    }

    public ArrayList<Veiculo> mostraVeiculos() {
        try {
            ArrayList<Veiculo> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.veiculo";
            PreparedStatement pesquisar = c.prepareStatement(sql);
            ResultSet resultado = pesquisar.executeQuery();
            while (resultado.next()) {
                Veiculo veiculo = new Veiculo();
                veiculo.setMarca(resultado.getString("marca"));
                veiculo.setModelo(resultado.getString("modelo"));
                veiculo.setAnoabricacao(resultado.getInt("anofabricacao"));
                veiculo.setCor(resultado.getString("cor"));
                veiculo.setPlaca(resultado.getString("placa"));
                veiculo.setPreco(resultado.getDouble("preco"));
                retorno.add(veiculo);
            }
            c.close();
            return retorno;
        } catch (SQLException ex) {
            System.err.println("Erro ao pesquisar veiculo");
            return null;
        }
    }

    public ArrayList<Veiculo> buscaVeiculo(String pesquisa) {
        try {
            ArrayList<Veiculo> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.veiculo WHERE modelo iLIKE '" + pesquisa + "%' OR marca iLIKE '" + pesquisa + "%'";
            PreparedStatement pesquisar = c.prepareStatement(sql);
            ResultSet resultado = pesquisar.executeQuery();
            while (resultado.next()) {
                Veiculo veiculo = new Veiculo();
                veiculo.setMarca(resultado.getString("marca"));
                veiculo.setModelo(resultado.getString("modelo"));
                veiculo.setAnoabricacao(resultado.getInt("anofabricacao"));
                veiculo.setCor(resultado.getString("cor"));
                veiculo.setPlaca(resultado.getString("placa"));
                veiculo.setPreco(resultado.getDouble("preco"));
                retorno.add(veiculo);
            }
            c.close();
            return retorno;
        } catch (SQLException ex) {
            System.err.println("Erro ao pesquisar veiculo");
            return null;
        }
    }

    public void gravarVeiculo(Veiculo dados) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "INSERT INTO interdisciplinarjbt.veiculo(marca, modelo, anofabricacao, cor, preco, placa)"
                    + " VALUES (?, ?, ?, ?, ?, ?);";
            PreparedStatement insercao = c.prepareStatement(sql);
            insercao.setString(1, dados.getMarca());
            insercao.setString(2, dados.getModelo());
            insercao.setInt(3, dados.getAnoabricacao());
            insercao.setString(4, dados.getCor());
            insercao.setDouble(5, dados.getPreco());
            insercao.setString(6, dados.getPlaca());
            insercao.executeQuery();
            c.close();
        } catch (SQLException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    public void deletarVeiculo(String placa) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "DELETE FROM interdisciplinarjbt.veiculo WHERE placa = '" + placa + "'";
            PreparedStatement trans = c.prepareStatement(sql);
            trans.executeQuery();
            c.close();
        } catch (SQLException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }
}
