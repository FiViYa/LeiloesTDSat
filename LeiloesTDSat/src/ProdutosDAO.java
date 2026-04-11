
/**
 *
 * @author Adm
 */

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public boolean cadastrarProduto (ProdutosDTO produto) {
        
        conn = new conectaDAO().connectDB();
        try {
            prep = conn.prepareStatement("INSERT INTO produtos (nome, valor, status) VALUES (?,?,?)");
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            prep.executeUpdate();
            JOptionPane.showMessageDialog(null, "Produto salvo!", "Sucesso", 1);
            return true;
        }
        catch (SQLException | NullPointerException e) {
            JOptionPane.showMessageDialog(null, "Produto não pôde ser salvo!", "Erro", 0);
            return false;
        }
    }
    
        public void venderProduto(int id) {
        conn = new conectaDAO().connectDB();
        try {       
            prep = conn.prepareStatement("UPDATE produtos SET status = ? WHERE id = ?");
            prep.setString(1, "Vendido");
            prep.setInt(2, id);
            if (prep.executeUpdate() == 0) {
                JOptionPane.showMessageDialog(null, "Produto não encontrado!", "Erro", 0);
            }
            else {
                JOptionPane.showMessageDialog(null, "Produto vendido!", "Sucesso", 1);
            }
        }
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Produto não pôde ser vendido!", "Erro", 0);
        }
    }
    
    public ArrayList<ProdutosDTO> listarProdutos() {
        conn = new conectaDAO().connectDB();
        try {
            prep = conn.prepareStatement("SELECT * FROM produtos");
            resultset = prep.executeQuery();
            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }
        }
        catch (SQLException e) {}
        return listagem;
    }
    
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {
        conn = new conectaDAO().connectDB();
        try {
            prep = conn.prepareStatement("SELECT * FROM produtos WHERE status = ?");
            prep.setString(1, "Vendido");
            resultset = prep.executeQuery();
            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }
        }
        catch (SQLException e) {}
        return listagem;
    }
}