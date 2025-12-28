package model.DAO;

import conexaodb.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Ingredientes;

public class IngredientesDAO {

    private Conexao conexao;
    private Connection conn;
    private PreparedStatement st;
    private ResultSet rs;

    public IngredientesDAO() throws SQLException {
        this.conexao = new Conexao();
        this.conn = this.conexao.conectar();

    }

    public boolean salvarIngredientes(Ingredientes ingrediente) throws SQLException {
        conexao.conectar();
        System.out.println("Conexao salvar bem sucedida ");
        try {
            st = this.conn.prepareStatement("INSERT INTO Ingredientes(nome, quantidade, data_compra, data_validade) VALUES (?,?,?,?)");
            st.setString(1, ingrediente.getNome());
            st.setInt(2, ingrediente.getQuantidade());
            st.setString(3, ingrediente.getDataCompra());
            st.setString(4, ingrediente.getValidadeIng());
            st.executeUpdate();

            System.out.println("Cadastro ingrediente bem sucedido ");
            return true; 
        } catch (SQLException ex) {
            System.out.println("Erro ao cadastrar ingrediente: " + ex.getMessage());
        }
        conexao.desconectar();
        return false;
    }

    public List<Ingredientes> listar() {
        try {
            this.conexao.conectar();
            st = this.conn.prepareStatement("SELECT*FROM ingredientes");

            ResultSet resultado = st.executeQuery();
            List<Ingredientes> retorno = new ArrayList<>();

            while (resultado.next()) {
                Ingredientes ing = new Ingredientes();
                ing.setId(resultado.getInt("id"));
                ing.setNome(resultado.getString("nome"));
                ing.setQuantidade(resultado.getInt("quantidade"));
                ing.setDataCompra(resultado.getString("data_compra"));
                ing.setValidadeIng(resultado.getString("data_validade"));
                retorno.add(ing);
            }
            return retorno;
        } catch (SQLException ex) {
            System.out.println("Erro ao buscar dados banco: " + ex.getMessage());
        }
        conexao.desconectar();
        return null;

    }

    public List<Ingredientes> listarNome(String nome) {
        try {
            this.conexao.conectar();
            st = this.conn.prepareStatement("SELECT*FROM ingredientes WHERE nome LIKE?");
            st.setString(1,"%" + nome + "%");
            ResultSet resultado = st.executeQuery();
            List<Ingredientes> retorno = new ArrayList<>();

            while (resultado.next()) {
                Ingredientes ing = new Ingredientes();
                ing.setId(resultado.getInt("id"));
                ing.setNome(resultado.getString("nome"));
                ing.setQuantidade(resultado.getInt("quantidade"));
                ing.setDataCompra(resultado.getString("data_compra"));
                ing.setValidadeIng(resultado.getString("data_validade"));
                retorno.add(ing);
            }
            return retorno;
        } catch (SQLException ex) {
            System.out.println("Erro ao buscar dados banco: " + ex.getMessage());
        }
        conexao.desconectar();
        return null;

    }


    public void alterar(Ingredientes alt) throws SQLException {
        conexao.conectar();
        System.out.println("Conexao alterar bem sucedida ");
        try {

            st = this.conn.prepareStatement("UPDATE Ingredientes SET nome=?, quantidade=?, data_compra=?, data_validade=? WHERE id=?");
            st.setString(1, alt.getNome());
            st.setInt(2, alt.getQuantidade());
            st.setString(3, alt.getDataCompra());
            st.setString(4, alt.getValidadeIng());
            st.setInt(5, alt.getId());
            st.executeUpdate();
            System.out.println("Atualização bem sucedida ");
        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar: " + ex.getMessage());
        }
        conexao.desconectar();
    }

    public void deletar(Integer id) {
        try {
            conexao.conectar();
            st = this.conn.prepareStatement("DELETE FROM ingredientes WHERE id=?");
            st.setInt(1, id);
            st.executeUpdate();
            System.out.println("Exclusao bem sucedida ");
        } catch (SQLException ex) {
            System.out.println("Erro ao excluir: " + ex.getMessage());
        }
        conexao.desconectar();
    }
}
