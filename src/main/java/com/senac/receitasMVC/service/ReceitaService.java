
package com.senac.receitasMVC.service;

import com.senac.receitasMVC.model.Receita;
import com.senac.receitasMVC.repository.ReceitaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class ReceitaService {
    @Autowired
    ReceitaRepository receitaRepository;
    
    public Receita salvar(Receita receita){
    
        receitaRepository.save(receita);
        return receita;
        
    }
    public List<Receita> buscarTodos(){
        return receitaRepository.findAll();
    }
    public Receita buscarPorId(Integer id){
         return receitaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Receita não encontrada"));
    }
    public void excluir (Integer id){
        Receita receitaEncontrada = buscarPorId(id);
                receitaRepository.deleteById(receitaEncontrada.getId());
    }
    public Receita atualizar(Integer id, Receita receita){
        Receita receitaEncontrada = buscarPorId(id);
        receitaEncontrada.setNomeReceita(receita.getNomeReceita());
        receitaEncontrada.setModoPreparo(receita.getModoPreparo());
        receitaEncontrada.setIngredientes(receita.getIngredientes());
        receitaRepository.save(receitaEncontrada);
        return receitaEncontrada;
    }
    

}
