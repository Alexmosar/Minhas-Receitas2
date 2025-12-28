/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package conexaodb;
import java.sql.DriverManager;
import java.sql.Connection;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

/**
 *
 * @author Usuário
 */
public class ConexaoTest {
    private static Connection conn;
    private static final String url = "jdbc:mysql://localhost:3306/minhas_receitas";
    private static final String user = "root";
    private static final String password = "Alexmosar@1";
    public ConexaoTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
          try {
            // Tenta estabelecer a conexão
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            fail("Falha ao conectar ao banco de dados: " + e.getMessage());
        }
    }
    
    @After
    public void tearDown() {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Conexão fechada.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
    }}
    

   
    @Test
    public void testConectar(){
        assertNotNull(conn, "A conexão com o banco de dados deve ser estabelecida");
   
    }

    /**
     * Test of desconectar method, of class Conexao.
     */
    @Test
    public void testDesconectar() {
        System.out.println("desconectar");
        Conexao instance = new Conexao();
        instance.desconectar();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
