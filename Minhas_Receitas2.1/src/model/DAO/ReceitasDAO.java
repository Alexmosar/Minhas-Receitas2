package model.DAO;

import conexaodb.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Receitas;

public class ReceitasDAO {

    private Conexao conexao;
    private Connection conn;
    private PreparedStatement st;
    private ResultSet rs;
   
    public ReceitasDAO() throws SQLException {
        this.conexao = new Conexao();
        this.conn = this.conexao.conectar();
    }

    public boolean salvarReceitas(Receitas receita) throws SQLException {
        
         System.out.println("Conexao Salvar bem sucedida ");
        try {
            st = this.conn.prepareStatement("INSERT INTO Receitas(nome_receita, ingredientes, modo_de_preparo) VALUES (?,?,?)");
            st.setString(1, receita.getNomeReceita());
            st.setString(2, receita.getIngrediente());
            st.setString(3, receita.getModoPreparo());
            st.executeUpdate();
          
            System.out.println("Cadastro receita bem sucedido ");
              return true;
        } catch (SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
        }
        conexao.desconectar();
         System.out.println("Desconexao salvar bem sucedida ");
         return false;
    }

    public List<Receitas> listarReceitas() {

        try {
            
             System.out.println("conexao Listar bem sucedida ");
            st = this.conn.prepareStatement("SELECT * FROM receitas");
            ResultSet resultado = st.executeQuery();
            List<Receitas> retorno = new ArrayList<>();
            while (resultado.next()) {
                Receitas rec = new Receitas();
                rec.setId(resultado.getInt("id"));
                rec.setNomeReceita(resultado.getString("nome_receita"));
                rec.setIngrediente(resultado.getString("ingredientes"));
                rec.setModoPreparo(resultado.getString("modo_de_preparo"));
                retorno.add(rec);
            }
            return retorno;
            // System.out.println("Listagem bem sucedida ");
        } catch (SQLException ex) {
            System.getLogger(Conexao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        conexao.desconectar();
         System.out.println("Desconexao listar bem sucedida ");
        return null;

    }

    public List<Receitas> listarReceitasNome(String nomeReceita) {

        try {
           
             System.out.println("conexao listaNome bem sucedida ");
            st = this.conn.prepareStatement("SELECT * FROM receitas WHERE nome_receita LIKE?");
            st.setString(1, "%" + nomeReceita + "%");
            ResultSet resultado = st.executeQuery();
            List<Receitas> retorno = new ArrayList<>();
            while (resultado.next()) {
                Receitas rec = new Receitas();
                rec.setId(resultado.getInt("id"));
                rec.setNomeReceita(resultado.getString("nome_receita"));
                rec.setIngrediente(resultado.getString("ingredientes"));
                rec.setModoPreparo(resultado.getString("modo_de_preparo"));
                retorno.add(rec);
            }
            return retorno;
            // System.out.println("Listagem bem sucedida ");
        } catch (SQLException ex) {
            System.getLogger(Conexao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        conexao.desconectar();
         System.out.println("Desconexao listanome bem sucedida ");
        return null;

    }

    public void alterarReceita(Receitas alt) throws SQLException {
       
         System.out.println("Conexao alterar bem sucedida ");
        try {
           
            st = this.conn.prepareStatement("UPDATE Receitas SET nome_receita=?,  modo_de_preparo=?, ingredientes=?  WHERE id=?");
            st.setString(1, alt.getNomeReceita());
            st.setString(2, alt.getModoPreparo());
            st.setString(3, alt.getIngrediente());
            st.setInt(4, alt.getId());
            st.executeUpdate();
            System.out.println("Atualização bem sucedida ");

        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar: " + ex.getMessage());
        }
        conexao.desconectar();
         System.out.println("Desconexao alterar bem sucedida ");
       
    }
    

    public void deletar(Integer id) {
        try {
           
             System.out.println("Conexao deletar bem sucedida ");
            st = this.conn.prepareStatement("DELETE FROM receitas WHERE id=?");
            st.setInt(1, id);
            st.executeUpdate();
            System.out.println("Exclusao bem sucedida ");
        } catch (SQLException ex) {
            System.out.println("Erro ao excluir: " + ex.getMessage());
        }
        conexao.desconectar();
         System.out.println("Desconexaxo deletar bem sucedida ");
    }
    
 
}
