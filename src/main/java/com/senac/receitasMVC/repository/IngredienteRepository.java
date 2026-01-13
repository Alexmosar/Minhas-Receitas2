
package com.senac.receitasMVC.repository;

import com.senac.receitasMVC.model.Ingrediente;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface IngredienteRepository
        extends JpaRepository<Ingrediente, Integer> {
}
