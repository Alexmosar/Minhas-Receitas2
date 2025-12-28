/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package model.DAO;

import java.sql.SQLException;
import java.util.List;
import static junit.runner.Version.id;
import model.Receitas;
import org.junit.After;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import org.mockito.junit.MockitoJUnitRunner;



/**
 *
 * @author Usuário
 */
@RunWith(MockitoJUnitRunner.class)
public class ReceitasDAOTest {
    @Mock
    private ReceitasDAO receitasdaoMock;
    public ReceitasDAOTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() throws SQLException {
        receitasdaoMock = new ReceitasDAO();
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of salvarReceitas method, of class ReceitasDAO.
     */
    @Test
    public void testSalvarReceitas() {
        try {
            /*   String expectativa = "SENAC";
            String atual = "SENAC";
            assertEquals(expectativa, atual);*/
            
            boolean esperado = true;
            Receitas receita = new Receitas(1, "teste","teste", "teste");
            //String nome = null;
            Mockito.when(receitasdaoMock.salvarReceitas(receita)).thenReturn(esperado);
            boolean resultadoobtido = receitasdaoMock.salvarReceitas(receita);
            assertEquals(resultadoobtido, true);
            assertEquals("teste", receita.getNomeReceita());
            verify(receitasdaoMock, times(1)).salvarReceitas(receita);
        } catch (SQLException ex) {
            System.getLogger(ReceitasDAOTest.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
       
      
    }
@Test
    public void testeSalvarReceitasNulo() throws Exception {
         String nome = null;
    assertNull("Variável é nula", nome);
    }
    @Test
       public void testBuscarReceitas() throws Exception {
        System.out.println("Teste de busca Receitas");
    assertTrue(receitasdaoMock.listarReceitas().size()>=2);
}
       
    
}
