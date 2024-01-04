
package Servicos;

import Conexao.Conexao;
import Model.Motocicleta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class ServicoMotocicletas {

    public ArrayList<Motocicleta> mostraMotocicletas() {
        try {
            ArrayList<Motocicleta> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.motocicleta";
            PreparedStatement pesquisar = c.prepareStatement(sql);
            ResultSet resultado = pesquisar.executeQuery();
            while (resultado.next()) {
                Motocicleta moto = new Motocicleta();
                moto.setMarca(resultado.getString("marca"));
                moto.setModelo(resultado.getString("modelo"));
                moto.setAnoabricacao(resultado.getInt("anofabricacao"));
                moto.setCor(resultado.getString("cor"));
                moto.setPreco(resultado.getDouble("preco"));
                retorno.add(moto);
            }
            c.close();
            return retorno;
        } catch (SQLException ex) {
            System.err.println("Erro ao pesquisar motocicleta");
            return null;
        }
    }

    public ArrayList<Motocicleta> buscaMotocicleta(String pesquisa) {
        try {
            ArrayList<Motocicleta> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.motocicleta WHERE modelo iLIKE '" + pesquisa + "%' OR marca iLIKE '" + pesquisa + "%'";
            PreparedStatement pesquisar = c.prepareStatement(sql);
            ResultSet resultado = pesquisar.executeQuery();
            while (resultado.next()) {
                Motocicleta moto = new Motocicleta();
                moto.setMarca(resultado.getString("marca"));
                moto.setModelo(resultado.getString("modelo"));
                moto.setAnoabricacao(resultado.getInt("anofabricacao"));
                moto.setCor(resultado.getString("cor"));
                moto.setPreco(resultado.getDouble("preco"));
                retorno.add(moto);
            }
            c.close();
            return retorno;
        } catch (SQLException ex) {
            System.err.println("Erro ao pesquisar motocicleta");
            return null;
        }
    }

    public void gravarMotocicleta(Motocicleta dados) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "INSERT INTO interdisciplinarjbt.motocicleta(marca, modelo, anofabricacao, cor, preco)"
                    + " VALUES (?, ?, ?, ?, ?, ?);";
            PreparedStatement insercao = c.prepareStatement(sql);
            insercao.setString(1, dados.getMarca());
            insercao.setString(2, dados.getModelo());
            insercao.setInt(3, dados.getAnoabricacao());
            insercao.setString(4, dados.getCor());
            insercao.setDouble(5, dados.getPreco());
            insercao.executeQuery();
            c.close();
        } catch (SQLException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    public void deletarMotocicleta(String modelo) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "DELETE FROM interdisciplinarjbt.motocicleta WHERE modelo = '" + modelo + "'";
            PreparedStatement trans = c.prepareStatement(sql);
            trans.executeQuery();
            c.close();
        } catch (SQLException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }
}
