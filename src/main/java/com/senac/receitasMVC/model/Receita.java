package com.senac.receitasMVC.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;
import com.senac.receitasMVC.model.ReceitaIngrediente;

@Data
@Entity
@Table(name = "Receita")
public class Receita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nomeReceita;

    
    private String modoPreparo;

  @OneToMany(mappedBy = "receita", cascade = CascadeType.ALL, orphanRemoval = true)
//@JoinTable(
  //  name = "receita_ingrediente",
    //joinColumns = @JoinColumn(name = "receita_id"),
   // inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
//)
private List<ReceitaIngrediente> ingredientes = new ArrayList<>();

  
     
}
