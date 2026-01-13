package com.senac.receitasMVC.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "receita_ingrediente")
public class ReceitaIngrediente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "receita_id")
    private Receita receita;

    @ManyToOne
    @JoinColumn(name = "ingrediente_id")
    private Ingrediente ingrediente;

    private String quantidade;
    private String tipo;
}
