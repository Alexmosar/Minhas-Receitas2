package com.senac.receitasMVC.repository;

import com.senac.receitasMVC.model.EstoqueIngrediente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstoqueIngredienteRepository extends JpaRepository<EstoqueIngrediente, Integer> {
}

