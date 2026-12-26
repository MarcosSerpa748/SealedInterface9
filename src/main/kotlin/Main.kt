package org.example

fun main() {
    val primeiroEstado = CarrinhoUIStates.PedidoConcluido(200.0)
    val primeiroEvento = CarrinhoUIEvents.NovoPedido

    val novoEstado = Utilitarios.alterarEstado(primeiroEvento,primeiroEstado)
    println(novoEstado)

    val segundoEvento = CarrinhoUIEvents.InserirProduto(Produto(3,"Macarrão",4.99))

    val novoEstado2 = Utilitarios.alterarEstado(segundoEvento,novoEstado)

    println(novoEstado2)

    val terceiroEvento = CarrinhoUIEvents.InserirProduto(Produto(7,"Arroz",1.99))

    val novoEstado3 = Utilitarios.alterarEstado(terceiroEvento,novoEstado2)

    println(novoEstado3)

    val quartoEvento = CarrinhoUIEvents.FinalizarPedido

    val novoEstado4 = Utilitarios.alterarEstado(quartoEvento,novoEstado3)

    println(novoEstado4)

    val quintoEvento = CarrinhoUIEvents.PagamentoAprovado

    val ultimoEstado = Utilitarios.alterarEstado(quintoEvento,novoEstado4)

    println(ultimoEstado)

}