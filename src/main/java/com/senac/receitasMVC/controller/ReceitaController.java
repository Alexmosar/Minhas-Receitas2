package com.senac.receitasMVC.controller;

import com.senac.receitasMVC.model.*;
import com.senac.receitasMVC.service.IngredienteService;
import com.senac.receitasMVC.service.ReceitaService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller

public class ReceitaController {

    @Autowired
    ReceitaService receitaService;
    @Autowired
    IngredienteService ingredienteService;
    List<Ingrediente> listaIngredientes = new ArrayList<>();
    List<Receita> listaReceitas = new ArrayList<>();

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("ingredientes");
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/inicio")
    public String inicio() {
        return "index";
    }

    @GetMapping("/cadastroR")
    public String cadastrarReceita(Model model) {
        model.addAttribute("receita", new Receita());
        model.addAttribute("ingredientes", ingredienteService.buscarTodos());
        return "cadastroR";
    }

  /*@PostMapping("/gravarR")
public String salvar(@ModelAttribute Receita receita,
                     @RequestParam("ingredientes") List<String> ingredientes,
                     RedirectAttributes redirectAttrs) {

  Receita receitaBanco;

    if (receita.getId() != null) {
        receitaBanco = receitaService.buscarPorId(receita.getId());
        receitaBanco.setNomeReceita(receita.getNomeReceita());
        receitaBanco.setModoPreparo(receita.getModoPreparo());
    } else {
        receitaBanco = receita;
    }

    receitaBanco.getIngredientes().clear();

    for (String item : ingredientes) {
        String[] dados = item.split(";");
        Integer idIngrediente = Integer.valueOf(dados[0]);
        String quantidade = dados[1];
        String tipo = dados[2];

        Ingrediente ing = ingredienteService.buscarPorId(idIngrediente);

        ReceitaIngrediente ri = new ReceitaIngrediente();
        ri.setIngrediente(ing);
        ri.setQuantidade(quantidade);
        ri.setTipo(tipo);
        ri.setReceita(receitaBanco);

        receitaBanco.getIngredientes().add(ri);
    }

    receitaService.criar(receitaBanco);

    return "redirect:/listagemR";
}*/
    @PostMapping("/gravarR")
public String salvar(@ModelAttribute Receita receitaForm,
                     @RequestParam("ingredientes") List<String> ingredientes) {

    Receita receita;

    // 👉 Se veio ID, é edição
    if (receitaForm.getId() != null) {
        receita = receitaService.buscarPorId(receitaForm.getId());
    } else {
        receita = new Receita();
    }

    // Atualiza campos simples
    receita.setNomeReceita(receitaForm.getNomeReceita());
    receita.setModoPreparo(receitaForm.getModoPreparo());

    // Limpa ingredientes antigos
    receita.getIngredientes().clear();

    // Recria os ingredientes
    for (String item : ingredientes) {
        String[] dados = item.split(";");

        Integer idIngrediente = Integer.valueOf(dados[0]);
        String quantidade = dados[1];
        String tipo = dados[2];

        Ingrediente ing = ingredienteService.buscarPorId(idIngrediente);

        ReceitaIngrediente ri = new ReceitaIngrediente();
        ri.setIngrediente(ing);
        ri.setQuantidade(quantidade);
        ri.setTipo(tipo);
        ri.setReceita(receita); // 🔴 Importantíssimo

        receita.getIngredientes().add(ri);
    }

    receitaService.salvar(receita);

    return "redirect:/listagemR";
}


    @GetMapping("/listagemR")
    public String listagemR(Model model) {
        model.addAttribute("receitas", receitaService.buscarTodos());
        return "listaReceitas";
    }

   @GetMapping("/receitas/detalhes/{id}")
public String exibirReceita(@PathVariable Integer id, Model model) {
    Receita receita = receitaService.buscarPorId(id);
    if (receita == null) {
        // Redireciona para listagem caso o ID não exista
        return "redirect:/receitas/listagemR";
    }
    model.addAttribute("receita", receita);
    return "detalhesReceita";
}


    @GetMapping("/exibirR")
    public String detalhes(Model model, @RequestParam String id) {
        Integer idReceita = Integer.parseInt(id);
        Receita receitaEncontrada = receitaService.buscarPorId(idReceita);
        List<Ingrediente> ingredientesEncontrados = new ArrayList();

        ingredientesEncontrados = ingredienteService.buscarTodos();
        model.addAttribute("receita", receitaEncontrada);
        model.addAttribute("ingrediente", new Ingrediente());
        model.addAttribute("ingredientes", ingredientesEncontrados);
        return "exibirR";
    }
    
    @GetMapping("/editar/{id}")
public String editar(@PathVariable Integer id, Model model) {
    Receita receita = receitaService.buscarPorId(id);

    if (receita == null) {
        return "redirect:/listagemR";
    }

    model.addAttribute("receita", receita);
    model.addAttribute("ingredientes", ingredienteService.buscarTodos());

    return "cadastroR";
}

@GetMapping("/excluir/{id}")
public String excluir(@PathVariable Integer id) {
    receitaService.excluir(id);
    return "redirect:/listagemR";
}


    @GetMapping("/cadastroI")
    public String cadastrarIngrediente(Model model) {
        model.addAttribute("ingrediente", new Ingrediente());
        return "cadastroI";
    }

    @PostMapping("/gravarI")
    public String salvarI(@ModelAttribute Ingrediente ingrediente, Model model) {
        //ingrediente.setId(listaIngredientes.size()+1);
        ingredienteService.criar(ingrediente);

        return "redirect:/listagemI";

    }

    @GetMapping("/listagemI")
    public String listagemI(Model model) {

        model.addAttribute("ingredientes", ingredienteService.buscarTodos());
        return "listaIngredientes";
    }
    @GetMapping("/editarI/{id}")
public String editarIngrediente(@PathVariable Integer id, Model model) {
    Ingrediente ingrediente = ingredienteService.buscarPorId(id);
    model.addAttribute("ingrediente", ingrediente);
    return "cadastroI"; // mesma tela de cadastro
}

@GetMapping("/excluirI/{id}")
public String excluirIngrediente(@PathVariable Integer id) {
    ingredienteService.excluir(id);
    return "redirect:/listagemI";
}


}
