function validarFormularioReceita() {

    const nomeReceita = document.querySelector('[name="nomeReceita"]');
    const modoPreparo = document.querySelector('[name="modoPreparo"]');
  const ingredientesSelecionados = document.getElementById("ingredientesSelecionados");



    // remove mensagens antigas
    document.querySelectorAll(".erro-js").forEach(e => e.remove());

    let valido = true;

    // ===== Nome da receita =====
    if (!nomeReceita.value || nomeReceita.value.trim().length < 3) {
        mostrarErro(nomeReceita, "O nome da receita deve ter ao menos 3 caracteres");
        valido = false;
    }

    // ===== Ingredientes =====
    if (!ingredientesSelecionados || ingredientesSelecionados.options.length === 0) {
        mostrarErro(
            document.getElementById("comboIngredientes"),
            "Adicione pelo menos um ingrediente"
        );
        valido = false;
    }

    // ===== Modo de preparo =====
    if (!modoPreparo.value || modoPreparo.value.trim().length < 10) {
        mostrarErro(modoPreparo, "O modo de preparo deve ter ao menos 10 caracteres");
        valido = false;
    }

    return valido;
}
function validarELimpar() {

    
    if (!validarFormularioReceita()) {
        return false; 
    }

    
    

    return true; 
}

/* ===== Função auxiliar ===== */
function mostrarErro(campo, mensagem) {
    const span = document.createElement("span");
    span.className = "erro-js";
    span.innerText = mensagem;
    campo.parentNode.appendChild(span);
}

function adicionarIngrediente() {
    const combo = document.getElementById("comboIngredientes");
    const qtd = document.getElementById("quantidadeIngrediente").value;
    const tipo = document.getElementById("tipoIngrediente").value;
    const lista = document.getElementById("listaIngredientes");
    const selectHidden = document.getElementById("ingredientesSelecionados");

    if (combo.value === "" || qtd === "" || tipo === "") {
        alert("Selecione ingrediente, quantidade e tipo.");
        return;
    }

    const id = combo.value;
    const nome = combo.options[combo.selectedIndex].text;

    // Monta exatamente como o Controller espera
    const valor = id + ";" + qtd + ";" + tipo;

    // Mostra na tela
    const li = document.createElement("li");
    li.textContent = nome + " - " + qtd + " " + tipo;
    lista.appendChild(li);

    // Cria option invisível
    const opt = document.createElement("option");
    opt.value = valor;
    opt.selected = true;
    opt.text = valor;

    selectHidden.appendChild(opt);

    // Limpa campos
    combo.value = "";
    document.getElementById("quantidadeIngrediente").value = "";
    document.getElementById("tipoIngrediente").value = "";
}



// Remove do select oculto
function removerOption(id, quantidade, tipo) {
    const select = document.getElementById("ingredientesSelecionados");
    const valor = id + ";" + quantidade + ";" + tipo;

    for (let i = 0; i < select.options.length; i++) {
        if (select.options[i].value === valor) {
            select.remove(i);
            break;
        }
    }
    window.onload = function () {
    let container = document.getElementById("ingredientesServidor");
    if (!container) return;

    let itens = container.children;

    for (let div of itens) {
        let id = div.dataset.id;
        let nome = div.dataset.nome;
        let quantidade = div.dataset.quantidade;
        let tipo = div.dataset.tipo;

        // Adiciona na lista visual
        let li = document.createElement("li");
        li.innerText = nome + " - " + quantidade + " - " + tipo;
        document.getElementById("listaIngredientes").appendChild(li);

        // Adiciona no select oculto
        let option = document.createElement("option");
        option.value = id + ";" + quantidade + ";" + tipo;
        option.text = nome;
        option.selected = true;

        document.getElementById("ingredientesSelecionados").appendChild(option);
    }
};

}






