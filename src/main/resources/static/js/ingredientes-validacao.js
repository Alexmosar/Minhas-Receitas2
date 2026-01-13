function validarFormularioIngrediente() {

    
    const nome = document.querySelector('[name="nome"]');
    const quantidade = document.querySelector('[name="quantidade"]');
    const tipo = document.querySelector('[name="tipo"]');
    const dataCompra = document.querySelector('[name="dataCompra"]');
    const validade = document.querySelector('[name="validadeIng"]');

    
    document.querySelectorAll('.erro-js').forEach(e => e.remove());

    let valido = true;

    
    if (!nome.value || nome.value.trim().length < 2) {
        mostrarErro(nome, "Informe um nome com pelo menos 2 caracteres");
        valido = false;
    }

    
    if (!quantidade.value || quantidade.value <= 0) {
        mostrarErro(quantidade, "A quantidade deve ser maior que zero");
        valido = false;
    }

    
    if (!tipo.value || tipo.value.trim() === "") {
        mostrarErro(tipo, "O tipo do ingrediente é obrigatório");
        valido = false;
    }

    
    if (!dataCompra.value) {
        mostrarErro(dataCompra, "Informe a data da compra");
        valido = false;
    }

    if (!validade.value) {
        mostrarErro(validade, "Informe a data de validade");
        valido = false;
    }

    if (dataCompra.value && validade.value) {
        if (validade.value < dataCompra.value) {
            mostrarErro(validade, "A validade não pode ser anterior à data da compra");
            valido = false;
        }
    }

    return valido; 
}


function mostrarErro(campo, mensagem) {
    const span = document.createElement("span");
    span.className = "erro-js";
    span.innerText = mensagem;
    campo.parentNode.appendChild(span);
}
function validarELimpar() {
    // validações aqui

    // só limpar se for cadastro
    const id = document.querySelector('input[name="id"]').value;
    if (!id) {
        document.querySelector('form').reset();
    }

    return true;
}

