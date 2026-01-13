
package com.senac.receitasMVC.controller;

import com.senac.receitasMVC.model.Ingrediente;
import com.senac.receitasMVC.service.IngredienteService;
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
@RequestMapping("/ingrediente")
public class IngredienteAPIController {
    
    @Autowired
    IngredienteService ingredienteService;
    @PostMapping("/adicionar")
    public ResponseEntity<Ingrediente> criar (@RequestBody Ingrediente ingrediente ){
        Ingrediente novoIngrediente = ingredienteService.criar(ingrediente);
        return new ResponseEntity<>(novoIngrediente, HttpStatus.CREATED);
    }
    @GetMapping("/listarTodos")
    public ResponseEntity<List> listar(){
        List<Ingrediente> listarTodosIngredientes= ingredienteService.buscarTodos();
        return new ResponseEntity<>(listarTodosIngredientes, HttpStatus.OK);
    }
    @GetMapping("/buscar/{id}")
    public ResponseEntity<Ingrediente> buscar (@PathVariable Integer id){
    Ingrediente ingredienteEncontrado = ingredienteService.buscarPorId(id);
    return new ResponseEntity<>(ingredienteEncontrado, HttpStatus.OK);
}
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Ingrediente> atualizar(@PathVariable Integer id, @RequestBody Ingrediente ingrediente){
    Ingrediente ingredienteAtualizado = ingredienteService.atualizar(id, ingrediente);
    return new ResponseEntity<>(ingredienteAtualizado, HttpStatus.OK);
}
    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Ingrediente> excluir(@PathVariable Integer id){
        ingredienteService.excluir(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
