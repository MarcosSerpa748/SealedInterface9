package org.example

sealed interface CarrinhoUIStates{
    data object Vazio: CarrinhoUIStates
    data class ComItens(val itens:List<Produto>, val cupomAplicado: Boolean, val mensagemErro:String?): CarrinhoUIStates
    data class FinalizandoPedido(val itens:List<Produto>, val cupomAplicado: Boolean): CarrinhoUIStates
    data class PedidoConcluido(val valorTotalPago:Double): CarrinhoUIStates

}