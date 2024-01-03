package Servicos;

import Conexao.Conexao;
import Model.Pagamento;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ServicoVenda {

    public void gravarVenda(Pagamento dados) {
        try {
            Connection c = Conexao.obeterConexao();
            String sql = "INSERT INTO interdisciplinarjbt.pagamento(datapagamento, valorpagamento,"
                    + " tipopagamento, nomeveiculo, cpfcliente) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement insercao = c.prepareStatement(sql);
            insercao.setString(1, dados.getData() + "");
            insercao.setDouble(2, dados.getValor());
            insercao.setString(3, dados.getTipo());
            insercao.setString(4, dados.getNomeVeiculo());
            insercao.setString(5, dados.getCpfCliente());
            insercao.executeQuery();
            c.close();
        } catch (SQLException ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    public ArrayList<Pagamento> mostraVendas() {
        try {
            ArrayList<Pagamento> retorno = new ArrayList<>();
            Connection c = Conexao.obeterConexao();
            String sql = "SELECT * FROM interdisciplinarjbt.pagamento";
            PreparedStatement pesquisar = c.prepareStatement(sql);
            ResultSet resultado = pesquisar.executeQuery();
            while (resultado.next()) {
                Pagamento pagamento = new Pagamento();
                pagamento.setData((resultado.getString("datapagamento")));
                pagamento.setValor(Double.valueOf(resultado.getString("valorpagamento")));
                pagamento.setTipo(resultado.getString("tipopagamento"));
                pagamento.setNomeVeiculo(resultado.getString("nomeveiculo"));
                pagamento.setCpfCliente(resultado.getString("cpfcliente"));
                retorno.add(pagamento);
            }
            c.close();
            return retorno;
        } catch (SQLException ex) {
            System.err.println("Erro ao pesquisar vendas");
            return null;
        }
    }
}
