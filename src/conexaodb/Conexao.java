package conexaodb;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class Conexao {

    Connection conn;
    public String url = "jdbc:mysql://localhost:3306/minhas_receitas";
    public String user = "root";
    public String password = "Alexmosar@1";

  

    public Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexao db bem sucedida ");
            
        } catch (ClassNotFoundException ex) {
            System.out.println(ex + "erro de conexao");
           
        }
        return conn;
    }

    public void desconectar() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Conexao inicial db encerrada");
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao desconectar");
        }
    }  
}
