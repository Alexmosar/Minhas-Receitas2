
package com.senac.receitasMVC.service;

import com.senac.receitasMVC.model.Ingrediente;
import com.senac.receitasMVC.repository.IngredienteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IngredienteService {
    @Autowired
    IngredienteRepository ingredienteRepository;
    
    public Ingrediente criar(Ingrediente ingrediente){
       // ingrediente.setId(null);
       return  ingredienteRepository.save(ingrediente);
        //return ingrediente;
    }
    public List<Ingrediente> buscarTodos(){
        return ingredienteRepository.findAll();
    }
    public Ingrediente buscarPorId(Integer id){
        return ingredienteRepository.findById(id).orElseThrow();
    }
    public void excluir(Integer id){
        Ingrediente ingredienteEncontrado = buscarPorId(id);
        ingredienteRepository.deleteById(ingredienteEncontrado.getId());
    }
    public Ingrediente atualizar(Integer id, Ingrediente ingrediente){
        Ingrediente ingredienteEncontrado = buscarPorId(id);
        ingredienteEncontrado.setNome(ingrediente.getNome());
        //ingredienteEncontrado.setQuantidade(ingrediente.getQuantidade());
       // ingredienteEncontrado.setTipo(ingrediente.getTipo());
        //ingredienteEncontrado.setDataCompra(ingrediente.getDataCompra());
      //  ingredienteEncontrado.setValidadeIng(ingrediente.getValidadeIng());
        ingredienteRepository.save(ingredienteEncontrado);
        return ingredienteEncontrado;
    }
    
    public List<Ingrediente> buscarPorIds(List<Integer> ids) {
    return ingredienteRepository.findAllById(ids);
}
}
