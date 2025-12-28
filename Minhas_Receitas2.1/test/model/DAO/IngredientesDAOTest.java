/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package model.DAO;

import java.sql.SQLException;
import java.util.List;
import model.Ingredientes;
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

@RunWith(MockitoJUnitRunner.class)
public class IngredientesDAOTest {
    @Mock
    private IngredientesDAO ingredientesDaoMock;
    public IngredientesDAOTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() throws SQLException {
        ingredientesDaoMock = new IngredientesDAO();
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of salvarIngredientes method, of class IngredientesDAO.
     */
    @Test
    public void testSalvarIngredientes() throws SQLException  {
         boolean esp = true;
            Ingredientes ing = new Ingredientes(1,"testes", 1, "2025-01-02", "2025-01-01");
           Mockito.when(ingredientesDaoMock.salvarIngredientes(ing)).thenReturn(esp);
            boolean resultadoObtido = ingredientesDaoMock.salvarIngredientes(ing);
            assertEquals(resultadoObtido,  true);
            assertEquals("testes",ing.getNome());
            verify(ingredientesDaoMock, times(1)).salvarIngredientes(ing);
            // TODO review the generated test code and remove the default call to fail.
            fail("The test case is a prototype.");
    }

   @Test
    public void testeSalvarIngredientesNulo() throws Exception {
         String nome = null;
    assertNull("Variável é nula", nome);
    }
    @Test
    public void testListar()throws Exception  {
             System.out.println("Teste de busca Ingredientes");
    assertTrue(ingredientesDaoMock.listar().size()>=2);
    }

}
