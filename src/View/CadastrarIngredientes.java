package View;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import model.DAO.IngredientesDAO;
import model.Ingredientes;

public class CadastrarIngredientes extends javax.swing.JFrame {

    Ingredientes objAlterar = null;

    public CadastrarIngredientes() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlGuiasIngredientes = new javax.swing.JTabbedPane();
        Cadastro = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtQuantidade = new javax.swing.JTextField();
        txtValidade = new javax.swing.JTextField();
        txtDataCompra = new javax.swing.JTextField();
        btnCadastrarIngredientes = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        btnAtualizar = new javax.swing.JButton();
        txtId = new javax.swing.JTextField();
        Consultar = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txtPesquisa = new javax.swing.JTextField();
        btnPesquisarIngrediente = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblIngredientes = new javax.swing.JTable();
        btnAlterarIngrediente = new javax.swing.JButton();
        btnAdicionarIngrediente = new javax.swing.JButton();
        btnExcluirIngrediente = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe Script", 2, 48)); // NOI18N
        jLabel1.setText("Minhas receitas");

        jLabel2.setFont(new java.awt.Font("Segoe Script", 2, 18)); // NOI18N
        jLabel2.setText("Ingredientes");

        jLabel3.setFont(new java.awt.Font("Segoe Script", 2, 18)); // NOI18N
        jLabel3.setText("Quantidade");

        jLabel4.setFont(new java.awt.Font("Segoe Script", 2, 18)); // NOI18N
        jLabel4.setText("Data de Compra");

        jLabel5.setFont(new java.awt.Font("Segoe Script", 2, 18)); // NOI18N
        jLabel5.setText("Validade");

        btnCadastrarIngredientes.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCadastrarIngredientes.setText("Cadastrar");
        btnCadastrarIngredientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarIngredientesActionPerformed(evt);
            }
        });

        btnVoltar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        btnAtualizar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAtualizar.setText("Atualizar");
        btnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarActionPerformed(evt);
            }
        });

        txtId.setEnabled(false);
        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout CadastroLayout = new javax.swing.GroupLayout(Cadastro);
        Cadastro.setLayout(CadastroLayout);
        CadastroLayout.setHorizontalGroup(
            CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CadastroLayout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, CadastroLayout.createSequentialGroup()
                            .addComponent(btnCadastrarIngredientes)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAtualizar)
                            .addGap(39, 39, 39)
                            .addComponent(btnVoltar))
                        .addGroup(CadastroLayout.createSequentialGroup()
                            .addGap(27, 27, 27)
                            .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(32, 32, 32)
                            .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtNome)
                                    .addComponent(txtQuantidade)
                                    .addComponent(txtValidade)
                                    .addComponent(txtDataCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(62, Short.MAX_VALUE))
        );
        CadastroLayout.setVerticalGroup(
            CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CadastroLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDataCompra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(txtValidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(72, 72, 72)
                .addGroup(CadastroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVoltar)
                    .addComponent(btnCadastrarIngredientes)
                    .addComponent(btnAtualizar))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        pnlGuiasIngredientes.addTab("Cadastro", Cadastro);

        jLabel6.setText("Ingrediente");

        txtPesquisa.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtPesquisaCaretUpdate(evt);
            }
        });
        txtPesquisa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPesquisaActionPerformed(evt);
            }
        });

        btnPesquisarIngrediente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/resources/icons8-search-48.png"))); // NOI18N
        btnPesquisarIngrediente.setText("Pesquisar");
        btnPesquisarIngrediente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisarIngredienteActionPerformed(evt);
            }
        });

        tblIngredientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome", "Quantidade", "Data Compra", "Validade"
            }
        ));
        jScrollPane1.setViewportView(tblIngredientes);

        btnAlterarIngrediente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/resources/icons8-change-100.png"))); // NOI18N
        btnAlterarIngrediente.setText("Alterar");
        btnAlterarIngrediente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarIngredienteActionPerformed(evt);
            }
        });

        btnAdicionarIngrediente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/resources/icons8-add-48.png"))); // NOI18N
        btnAdicionarIngrediente.setText("Adicionar");
        btnAdicionarIngrediente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarIngredienteActionPerformed(evt);
            }
        });

        btnExcluirIngrediente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/main/resources/icons8-cancel-48.png"))); // NOI18N
        btnExcluirIngrediente.setText("Excluir");
        btnExcluirIngrediente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirIngredienteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout ConsultarLayout = new javax.swing.GroupLayout(Consultar);
        Consultar.setLayout(ConsultarLayout);
        ConsultarLayout.setHorizontalGroup(
            ConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ConsultarLayout.createSequentialGroup()
                .addGroup(ConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 384, Short.MAX_VALUE)
                    .addGroup(ConsultarLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPesquisa)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(ConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAdicionarIngrediente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAlterarIngrediente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPesquisarIngrediente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnExcluirIngrediente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        ConsultarLayout.setVerticalGroup(
            ConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ConsultarLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(ConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnPesquisarIngrediente)
                    .addComponent(txtPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(ConsultarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(ConsultarLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(ConsultarLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnAlterarIngrediente, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAdicionarIngrediente, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(202, 202, 202)
                        .addComponent(btnExcluirIngrediente)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlGuiasIngredientes.addTab("Consultar", Consultar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlGuiasIngredientes, javax.swing.GroupLayout.PREFERRED_SIZE, 565, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlGuiasIngredientes, javax.swing.GroupLayout.PREFERRED_SIZE, 494, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pnlGuiasIngredientes.getAccessibleContext().setAccessibleName("Consulta");

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        TelaInicial tela = new TelaInicial();
        tela.setVisible(true);
        dispose();

    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnCadastrarIngredientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarIngredientesActionPerformed
        Ingredientes ingrediente = new Ingredientes();
        ingrediente.setNome(txtNome.getText());
        ingrediente.setQuantidade((int) Double.parseDouble(txtQuantidade.getText()));
        ingrediente.setDataCompra(txtDataCompra.getText());
        ingrediente.setValidadeIng(txtValidade.getText());
       
        try {
            IngredientesDAO dao = new IngredientesDAO();
            dao.salvarIngredientes(ingrediente);
        } catch (SQLException ex) {
            Logger.getLogger(CadastrarIngredientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        JOptionPane.showMessageDialog(this, ""
                + "cadastro realizado com sucesso");
        JOptionPane.showMessageDialog(null, "Os seguintes dados foram cadastrados com sucesso: \n"
                + "\n Ingrediente: " + txtNome.getText()
                + "\n Quantidade: " + txtQuantidade.getText()
                + "\n Data Compra: " + txtDataCompra.getText()
                + "\n Validade:" + txtValidade.getText()
        );
        limparCampos();

    }//GEN-LAST:event_btnCadastrarIngredientesActionPerformed

    private void btnPesquisarIngredienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarIngredienteActionPerformed

        DefaultTableModel tabelaIngredientes = (DefaultTableModel) tblIngredientes.getModel();

        try {
            preencherTabela();
            tabelaIngredientes.setRowCount(0);
            preencherTabela();
        } catch (SQLException ex) {
            System.getLogger(CadastrarIngredientes.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }


    }//GEN-LAST:event_btnPesquisarIngredienteActionPerformed

    private void btnAlterarIngredienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarIngredienteActionPerformed
        DefaultTableModel tabelaIngredientes = (DefaultTableModel) tblIngredientes.getModel();
        int linhaSelecionada = tblIngredientes.getSelectedRow();

        if (linhaSelecionada >= 0) {

            pnlGuiasIngredientes.setSelectedIndex(0);
            txtId.setText(tabelaIngredientes.getValueAt(linhaSelecionada, 0).toString());
            txtNome.setText(tabelaIngredientes.getValueAt(linhaSelecionada, 1).toString());
            txtQuantidade.setText(tabelaIngredientes.getValueAt(linhaSelecionada, 2).toString());
            txtDataCompra.setText(tabelaIngredientes.getValueAt(linhaSelecionada, 3).toString());
            txtValidade.setText(tabelaIngredientes.getValueAt(linhaSelecionada, 4).toString());

        } else {
            JOptionPane.showMessageDialog(rootPane, "Selecione um ingrediente");
        }
    }//GEN-LAST:event_btnAlterarIngredienteActionPerformed

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed
        Ingredientes ingrediente = new Ingredientes();
        ingrediente.setId(Integer.parseInt(txtId.getText()));
        ingrediente.setNome(txtNome.getText());
        ingrediente.setQuantidade(Integer.parseInt(txtQuantidade.getText()));
        ingrediente.setDataCompra(txtDataCompra.getText());
        ingrediente.setValidadeIng(txtValidade.getText());

        try {
            IngredientesDAO dao = new IngredientesDAO();
            dao.alterar(ingrediente);
        } catch (SQLException ex) {
            System.getLogger(CadastrarIngredientes.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }


    }//GEN-LAST:event_btnAtualizarActionPerformed

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        Ingredientes ingrediente = new Ingredientes();
        txtId.setText(String.valueOf(ingrediente.getId()));
    }//GEN-LAST:event_txtIdActionPerformed

    private void btnExcluirIngredienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirIngredienteActionPerformed

        int linhaSelecionada = tblIngredientes.getSelectedRow();

        if (linhaSelecionada >= 0) {
            DefaultTableModel tabelaIngredientes = (DefaultTableModel) tblIngredientes.getModel();
            int id = Integer.parseInt(tabelaIngredientes.getValueAt(linhaSelecionada, 0).toString());

            try {
                IngredientesDAO dao = new IngredientesDAO();
                dao.deletar(id);
                JOptionPane.showMessageDialog(rootPane, "Exclusão efetuada com sucesso");

                tabelaIngredientes.setRowCount(0);
                preencherTabela();
            } catch (SQLException ex) {
                System.getLogger(CadastrarIngredientes.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

        } else {
            JOptionPane.showMessageDialog(rootPane, "Selecione uma receita");
        }

    }//GEN-LAST:event_btnExcluirIngredienteActionPerformed

    private void btnAdicionarIngredienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarIngredienteActionPerformed
        pnlGuiasIngredientes.setSelectedIndex(0);
    }//GEN-LAST:event_btnAdicionarIngredienteActionPerformed

    private void txtPesquisaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPesquisaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPesquisaActionPerformed

    private void txtPesquisaCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtPesquisaCaretUpdate
        try {
            preencherTabelaNome();
        } catch (SQLException ex) {
            System.getLogger(CadastrarIngredientes.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_txtPesquisaCaretUpdate

    private void preencherTabela() throws SQLException {
        IngredientesDAO ps = new IngredientesDAO();
        List<Ingredientes> listaIngredientes = ps.listar();
        DefaultTableModel tabelaIngredientes = (DefaultTableModel) tblIngredientes.getModel();
        tabelaIngredientes.setNumRows(0);
        tblIngredientes.setRowSorter(new TableRowSorter(tabelaIngredientes));
        for (Ingredientes ing : listaIngredientes) {
            Object[] obj = new Object[]{
                String.valueOf(ing.getId()),
                String.valueOf(ing.getNome()),
                String.valueOf(ing.getQuantidade()),
                String.valueOf(ing.getDataCompra()),
                String.valueOf(ing.getValidadeIng())
            };
            tabelaIngredientes.addRow(obj);
        }
    }

    private void preencherTabelaNome() throws SQLException {
        String nome = txtPesquisa.getText();
        IngredientesDAO ps = new IngredientesDAO();
        List<Ingredientes> listaNome = ps.listarNome(nome);
        DefaultTableModel tabelaIngredientes = (DefaultTableModel) tblIngredientes.getModel();
        tabelaIngredientes.setNumRows(0);
        tblIngredientes.setRowSorter(new TableRowSorter(tabelaIngredientes));
        for (Ingredientes ing : listaNome) {
            Object[] obj = new Object[]{
                String.valueOf(ing.getId()),
                String.valueOf(ing.getNome()),
                String.valueOf(ing.getQuantidade()),
                String.valueOf(ing.getDataCompra()),
                String.valueOf(ing.getValidadeIng())
            };
            tabelaIngredientes.addRow(obj);
        }
    }

    private void atualizarIngrediente() throws SQLException {
        Ingredientes ingrediente = new Ingredientes();
        ingrediente.setId(Integer.parseInt(txtId.getText()));
        ingrediente.setNome(txtNome.getText());
        ingrediente.setQuantidade(Integer.parseInt(txtQuantidade.getText()));
        ingrediente.setDataCompra(txtDataCompra.getText());
        ingrediente.setValidadeIng(txtValidade.getText());

        IngredientesDAO dao = new IngredientesDAO();
        dao.alterar(ingrediente);
        limparCampos();
    }

    public void limparCampos() {
        txtNome.setText("");
        txtQuantidade.setText("");
        txtDataCompra.setText("");
        txtValidade.setText("");
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(CadastrarIngredientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CadastrarIngredientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CadastrarIngredientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CadastrarIngredientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CadastrarIngredientes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Cadastro;
    private javax.swing.JPanel Consultar;
    private javax.swing.JButton btnAdicionarIngrediente;
    private javax.swing.JButton btnAlterarIngrediente;
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnCadastrarIngredientes;
    private javax.swing.JButton btnExcluirIngrediente;
    private javax.swing.JButton btnPesquisarIngrediente;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane pnlGuiasIngredientes;
    private javax.swing.JTable tblIngredientes;
    private javax.swing.JTextField txtDataCompra;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPesquisa;
    private javax.swing.JTextField txtQuantidade;
    private javax.swing.JTextField txtValidade;
    // End of variables declaration//GEN-END:variables
}
