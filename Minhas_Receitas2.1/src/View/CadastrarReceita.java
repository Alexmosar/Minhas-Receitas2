/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import conexaodb.Conexao;
import java.util.List;
import javax.swing.table.TableRowSorter;

import model.DAO.ReceitasDAO;
import model.Receitas;

public class CadastrarReceita extends javax.swing.JFrame {

    public CadastrarReceita() {
        initComponents();
    }

    CadastrarReceita(VisualizarReceita aThis) {
        txtNomeReceita.getText();
        txtIngredientes.getText();
        txtmodo.getText();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlGuiasCadastroReceitas = new javax.swing.JTabbedPane();
        cadastroRec = new javax.swing.JPanel();
        txtNomeReceita = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnCadastrarReceita = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtIngredientes = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtmodo = new javax.swing.JTextArea();
        btnAtualizarReceita = new javax.swing.JButton();
        txtIdM = new javax.swing.JTextField();
        consultaRec = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtPesquisaM = new javax.swing.JTextField();
        btnPesquisar = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblReceitasM = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe Script", 2, 48)); // NOI18N
        jLabel1.setText("Minhas receitas");

        btnCadastrarReceita.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCadastrarReceita.setText("Cadastrar");
        btnCadastrarReceita.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarReceitaActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe Script", 2, 18)); // NOI18N
        jLabel2.setText("Nome da Receita");

        btnVoltar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe Script", 2, 18)); // NOI18N
        jLabel3.setText("Modo de preparo");

        txtIngredientes.setColumns(20);
        txtIngredientes.setRows(5);
        jScrollPane1.setViewportView(txtIngredientes);

        jLabel4.setFont(new java.awt.Font("Segoe Script", 2, 18)); // NOI18N
        jLabel4.setText("Ingredientes");

        txtmodo.setColumns(20);
        txtmodo.setRows(5);
        jScrollPane4.setViewportView(txtmodo);

        btnAtualizarReceita.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAtualizarReceita.setText("Atualizar");
        btnAtualizarReceita.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarReceitaActionPerformed(evt);
            }
        });

        txtIdM.setEnabled(false);

        javax.swing.GroupLayout cadastroRecLayout = new javax.swing.GroupLayout(cadastroRec);
        cadastroRec.setLayout(cadastroRecLayout);
        cadastroRecLayout.setHorizontalGroup(
            cadastroRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cadastroRecLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(96, 96, 96))
            .addGroup(cadastroRecLayout.createSequentialGroup()
                .addGroup(cadastroRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(cadastroRecLayout.createSequentialGroup()
                        .addGap(441, 441, 441)
                        .addComponent(txtIdM, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(cadastroRecLayout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(cadastroRecLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2)
                        .addGap(30, 30, 30)
                        .addComponent(txtNomeReceita, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(cadastroRecLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(cadastroRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(cadastroRecLayout.createSequentialGroup()
                                .addComponent(btnCadastrarReceita)
                                .addGap(81, 81, 81)
                                .addComponent(btnAtualizarReceita)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnVoltar))
                            .addGroup(cadastroRecLayout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(74, Short.MAX_VALUE))
        );
        cadastroRecLayout.setVerticalGroup(
            cadastroRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cadastroRecLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(cadastroRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNomeReceita, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIdM, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(cadastroRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(cadastroRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(cadastroRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCadastrarReceita)
                    .addComponent(btnAtualizarReceita)
                    .addComponent(btnVoltar))
                .addContainerGap(60, Short.MAX_VALUE))
        );

        pnlGuiasCadastroReceitas.addTab("Cadastro", cadastroRec);

        jLabel5.setText("Receita");

        txtPesquisaM.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtPesquisaMCaretUpdate(evt);
            }
        });

        btnPesquisar.setText("Pesquisar");
        btnPesquisar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisarActionPerformed(evt);
            }
        });

        btnAlterar.setText("Alterar");
        btnAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        tblReceitasM.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome", "Ingredientes", "Modo de preparo"
            }
        ));
        jScrollPane2.setViewportView(tblReceitasM);

        javax.swing.GroupLayout consultaRecLayout = new javax.swing.GroupLayout(consultaRec);
        consultaRec.setLayout(consultaRecLayout);
        consultaRecLayout.setHorizontalGroup(
            consultaRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(consultaRecLayout.createSequentialGroup()
                .addGroup(consultaRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(consultaRecLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel5)
                        .addGap(33, 33, 33)
                        .addComponent(txtPesquisaM, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46)
                        .addGroup(consultaRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlterar)
                            .addComponent(btnPesquisar)
                            .addComponent(btnExcluir)))
                    .addGroup(consultaRecLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(119, Short.MAX_VALUE))
        );
        consultaRecLayout.setVerticalGroup(
            consultaRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(consultaRecLayout.createSequentialGroup()
                .addGroup(consultaRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(consultaRecLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel5))
                    .addGroup(consultaRecLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(consultaRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnPesquisar)
                            .addComponent(txtPesquisaM, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(5, 5, 5)
                .addComponent(btnAlterar)
                .addGap(18, 18, 18)
                .addComponent(btnExcluir)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(125, Short.MAX_VALUE))
        );

        pnlGuiasCadastroReceitas.addTab("Alteração", consultaRec);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlGuiasCadastroReceitas)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlGuiasCadastroReceitas, javax.swing.GroupLayout.DEFAULT_SIZE, 623, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPesquisarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarActionPerformed
        DefaultTableModel tabelaReceitas = (DefaultTableModel) tblReceitasM.getModel();
        
        try {
            preencherTabelaM();
            tabelaReceitas.setRowCount(0);
            preencherTabelaM();
        } catch (SQLException ex) {
            System.getLogger(CadastrarReceita.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnPesquisarActionPerformed

    private void txtPesquisaMCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtPesquisaMCaretUpdate
        try {
            preencherTabelaNomeM();
        } catch (SQLException ex) {
            System.getLogger(CadastrarReceita.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_txtPesquisaMCaretUpdate

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        DefaultTableModel tabelaReceitas = (DefaultTableModel) tblReceitasM.getModel();
        int linhaSelecionadaM = tblReceitasM.getSelectedRow();
        if (linhaSelecionadaM >= 0) {
            pnlGuiasCadastroReceitas.setSelectedIndex(0);
            txtIdM.setText(tabelaReceitas.getValueAt(linhaSelecionadaM, 0).toString());
            txtNomeReceita.setText(tabelaReceitas.getValueAt(linhaSelecionadaM, 1).toString());
            txtIngredientes.setText(tabelaReceitas.getValueAt(linhaSelecionadaM, 2).toString());
            txtmodo.setText(tabelaReceitas.getValueAt(linhaSelecionadaM, 3).toString());
        } else {
            JOptionPane.showMessageDialog(rootPane, "Selecione uma receita");
        }
    }//GEN-LAST:event_btnAlterarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        int linhaSelecionadaM = tblReceitasM.getSelectedRow();
        if (linhaSelecionadaM >= 0) {
            DefaultTableModel tabelaReceitas = (DefaultTableModel) tblReceitasM.getModel();
            int id = Integer.parseInt(tabelaReceitas.getValueAt(linhaSelecionadaM, 0).toString());

            try {
                ReceitasDAO dao = new ReceitasDAO();
                dao.deletar(id);
                JOptionPane.showMessageDialog(rootPane, "Exclusão efetuada com sucesso");
                tabelaReceitas.setRowCount(0);
                preencherTabelaM();
            } catch (SQLException ex) {
                System.getLogger(CadastrarReceita.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnAtualizarReceitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarReceitaActionPerformed
        Receitas receita = new Receitas();
        receita.setNomeReceita(txtNomeReceita.getText());
        receita.setModoPreparo(txtIngredientes.getText());
        receita.setIngrediente(txtmodo.getText());

        try {
            ReceitasDAO dao = new ReceitasDAO();
            dao.alterarReceita(receita);
        } catch (SQLException ex) {
            System.getLogger(CadastrarReceita.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnAtualizarReceitaActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        TelaInicial tela = new TelaInicial();
        tela.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnCadastrarReceitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarReceitaActionPerformed
        Receitas receita = new Receitas();
        receita.setNomeReceita(txtNomeReceita.getText());
        receita.setModoPreparo(txtIngredientes.getText());
        receita.setIngrediente(txtmodo.getText());

        try {
            ReceitasDAO dao = new ReceitasDAO();
            dao.salvarReceitas(receita);
        } catch (SQLException ex) {
            Logger.getLogger(CadastrarReceita.class.getName()).log(Level.SEVERE, null, ex);
        }
        JOptionPane.showMessageDialog(this, ""
            + "cadastro realizado com sucesso");
        JOptionPane.showMessageDialog(null, "Os seguintes dados foram cadastrados com sucesso: \n"
            + "\n Nome Receita: " + txtNomeReceita.getText()
            + "\n Modo de Preparo: " + txtIngredientes.getText()
            + "\n Ingredientes:" + txtmodo.getText()
        );
        limparCampos();
    }//GEN-LAST:event_btnCadastrarReceitaActionPerformed
    private void preencherTabelaM() throws SQLException {
        ReceitasDAO dao = new ReceitasDAO();
        List<Receitas> listaReceitas = dao.listarReceitas();
        DefaultTableModel tabelaReceitas = (DefaultTableModel) tblReceitasM.getModel();
        tblReceitasM.setRowSorter(new TableRowSorter(tabelaReceitas));
        for (Receitas rec : listaReceitas) {
            Object[] obj = new Object[]{
                String.valueOf(rec.getId()),
                String.valueOf(rec.getNomeReceita()),
                String.valueOf(rec.getIngrediente()),
                String.valueOf(rec.getModoPreparo())
            };
            tabelaReceitas.addRow(obj);
        }
    }

    private void preencherTabelaNomeM() throws SQLException {
        String nomeR = txtPesquisaM.getText();
        ReceitasDAO dao = new ReceitasDAO();
        List<Receitas> listaNome = dao.listarReceitasNome(nomeR);
        DefaultTableModel tabelaReceitas = (DefaultTableModel) tblReceitasM.getModel();
        tabelaReceitas.setNumRows(0);
        tblReceitasM.setRowSorter(new TableRowSorter(tabelaReceitas));
        for (Receitas rec : listaNome) {
            Object[] obj = new Object[]{
                String.valueOf(rec.getId()),
                String.valueOf(rec.getNomeReceita()),
                String.valueOf(rec.getIngrediente()),
                String.valueOf(rec.getModoPreparo())
            };
            tabelaReceitas.addRow(obj);
        }
    }

    public void limparCampos() {
        txtNomeReceita.setText("");
        txtIngredientes.setText("");
        txtmodo.setText("");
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
            java.util.logging.Logger.getLogger(CadastrarReceita.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CadastrarReceita.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CadastrarReceita.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CadastrarReceita.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CadastrarReceita().setVisible(true);
            }
        });
    }
    /* public DefaultTableModel montarTabelaIngredienteReceita(){
       String[] colunas = {"Ingrediente","Quantidade","tipo"};
        DefaultTableModel tabelaing = new DefaultTableModel(colunas, 0);
        ArrayList<Receitas> listarec = ListaReceitas.listar();
        //ArrayList<Receitas> lista = ListaIngredientes.listar();
         for (int g = 0; g < listarec.size(); g++) {
            Receitas i = listarec.get(g);
            
            String[] linhas = {
             i.getIngrediente().toString(),
             i.getQuantidadeReceita(),
             //Integer.toString(i.getQuantidadeReceita()),
             i.getSelecao(),
            };
            
            tabelaing.addRow(linhas);
        }
        
        return tabelaing;
    }*/

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnAtualizarReceita;
    private javax.swing.JButton btnCadastrarReceita;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnPesquisar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JPanel cadastroRec;
    private javax.swing.JPanel consultaRec;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTabbedPane pnlGuiasCadastroReceitas;
    private javax.swing.JTable tblReceitasM;
    private javax.swing.JTextField txtIdM;
    private javax.swing.JTextArea txtIngredientes;
    private javax.swing.JTextField txtNomeReceita;
    private javax.swing.JTextField txtPesquisaM;
    private javax.swing.JTextArea txtmodo;
    // End of variables declaration//GEN-END:variables
}
