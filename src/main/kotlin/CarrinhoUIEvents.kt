package org.example

sealed interface CarrinhoUIEvents{
    data object NovoPedido: CarrinhoUIEvents
    data class InserirProduto(val produto:Produto): CarrinhoUIEvents
    data class RetirarItem(val indicie:Int): CarrinhoUIEvents
    data object AplicarCupom: CarrinhoUIEvents
    data object FinalizarPedido: CarrinhoUIEvents
    data class PagamentoRecusado(val motivo:String): CarrinhoUIEvents
    data object PagamentoAprovado: CarrinhoUIEvents

}