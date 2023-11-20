package Servicos;

import Conexao.Conexao;
import Model.Veiculo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;

public class ServicoVeiculos {

    public ArrayList<Veiculo> pesquisaVeiculo(String pesquisa) {

        try {
            ArrayList<Veiculo> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.veiculo WHERE modelo LIKE '" + pesquisa + "'";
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

    public ArrayList<Veiculo> filtraVeiculo(Vector<String> filtro) {
        try {
            ArrayList<Veiculo> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.veiculo WHERE marca = '";
            for (int i = 0; i < filtro.size(); i++) {
                if (filtro.size() - 1 != i) {
                    sql += filtro.get(i) + "' OR marca = '";
                } else {
                    sql += filtro.get(i) + "';";
                }
            }
            System.out.println(sql);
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
            String sql = "SELECT * FROM interdisciplinarjbt.veiculo WHERE modelo COLLATE '" + pesquisa + "%' OR marca COLLATE '" + pesquisa + "%'";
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
}
