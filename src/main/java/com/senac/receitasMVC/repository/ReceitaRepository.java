package com.senac.receitasMVC.repository;


import com.senac.receitasMVC.model.Receita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ReceitaRepository extends JpaRepository<Receita, Integer> {
}
