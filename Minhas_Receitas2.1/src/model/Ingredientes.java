 
package model;

import java.util.Date;


public class Ingredientes {
    private int id;
    private String nome;
    private int quantidade;
    private String tipo;
    private String dataCompra;
    private String validadeIng;

    public Ingredientes(int id, String nome, int quantidade, String tipo, String dataCompra, String validadeIng) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.tipo = tipo;
        this.dataCompra = dataCompra;
        this.validadeIng = validadeIng;
    }

    public Ingredientes() {
    }

    public Ingredientes(int id, String nome, int quantidade, String dataCompra, String validade) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Ingredientes(String nome, int quantidade, String dataCompra, String validade) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   

   

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(String dataCompra) {
        this.dataCompra = dataCompra;
    }

    public String getValidadeIng() {
        return validadeIng;
    }

    public void setValidadeIng(String validadeIng) {
        this.validadeIng = validadeIng;
    }



  
}
