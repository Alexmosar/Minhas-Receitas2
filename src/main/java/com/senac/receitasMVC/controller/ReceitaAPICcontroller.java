
package com.senac.receitasMVC.controller;

import com.senac.receitasMVC.model.Receita;
import com.senac.receitasMVC.service.ReceitaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/receita")
public class ReceitaAPICcontroller {
    @Autowired
    ReceitaService receitaService;
    @PostMapping("/adicionar")
    public ResponseEntity<Receita> criar(@RequestBody Receita receita){
        Receita novaReceita = receitaService.salvar(receita);
        return new ResponseEntity<>(novaReceita, HttpStatus.CREATED);
    }
    @GetMapping("/listarTodos")
    public ResponseEntity<List> listar(){
        List<Receita> listarTodasReceitas = receitaService.buscarTodos();
        return new ResponseEntity<>(listarTodasReceitas, HttpStatus.OK);        
    }
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Receita> buscar(@PathVariable Integer id){
        Receita receitaEncontrada = receitaService.buscarPorId(id);
        return new ResponseEntity<>(receitaEncontrada, HttpStatus.OK);
    }
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Receita> atualizar(@PathVariable Integer id, @RequestBody Receita receita){
        Receita receitaAtualizada = receitaService.atualizar(id, receita);
        return new ResponseEntity<>(receitaAtualizada, HttpStatus.OK);
    }
    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Receita> excluir(@PathVariable Integer id){
        receitaService.excluir(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
