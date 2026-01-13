package com.senac.receitasMVC.service;

import com.senac.receitasMVC.model.EstoqueIngrediente;
import com.senac.receitasMVC.repository.EstoqueIngredienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstoqueIngredienteService {

    @Autowired
    private EstoqueIngredienteRepository repository;

    public EstoqueIngrediente salvar(EstoqueIngrediente estoque) {
        return repository.save(estoque);
    }

    public List<EstoqueIngrediente> buscarTodos() {
        return repository.findAll();
    }
}

