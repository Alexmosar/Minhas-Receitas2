package com.senac.receitasMVC.controller;

import com.senac.receitasMVC.model.EstoqueIngrediente;
import com.senac.receitasMVC.service.EstoqueIngredienteService;
import com.senac.receitasMVC.service.IngredienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/estoque")
public class EstoqueIngredienteController {

    @Autowired
    private EstoqueIngredienteService estoqueService;

    @Autowired
    private IngredienteService ingredienteService;

    // Abre a tela de cadastro
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("estoqueIngrediente", new EstoqueIngrediente());
        model.addAttribute("ingredientes", ingredienteService.buscarTodos());
        return "cadastroRE";
    }

    // Salva a compra do ingrediente
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute EstoqueIngrediente estoque) {
        estoqueService.salvar(estoque);
        return "redirect:/estoque/lista";
    }

    // Lista o estoque
    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("estoque", estoqueService.buscarTodos());
        return "listaIngredientesEstoque"; // sua tela de listagem de estoque
    }
}
