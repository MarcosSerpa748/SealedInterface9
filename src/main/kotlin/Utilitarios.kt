package org.example

object Utilitarios{

    fun alterarEstado(evento: CarrinhoUIEvents,estado: CarrinhoUIStates): CarrinhoUIStates = when(evento){
        CarrinhoUIEvents.NovoPedido ->{
            when(estado){
                is CarrinhoUIStates.FinalizandoPedido,CarrinhoUIStates.Vazio -> estado
                is CarrinhoUIStates.ComItens,is CarrinhoUIStates.PedidoConcluido -> CarrinhoUIStates.Vazio
            }
        }
        is CarrinhoUIEvents.InserirProduto ->{
            when(estado){
                CarrinhoUIStates.Vazio -> CarrinhoUIStates.ComItens(mutableListOf(evento.produto),false,null)
                is CarrinhoUIStates.ComItens -> CarrinhoUIStates.ComItens(estado.itens.plus(evento.produto),false,null)
                is CarrinhoUIStates.PedidoConcluido,is CarrinhoUIStates.FinalizandoPedido -> estado
            }
        }
        is CarrinhoUIEvents.RetirarItem ->{
            when(estado){
                is CarrinhoUIStates.ComItens ->{
                    val itemEspecifico = estado.itens.get(evento.indicie)

                    if (estado.itens.contains(itemEspecifico)){
                        println("Item ${itemEspecifico.nome} removido da sua lista!")
                        val novoEstado = CarrinhoUIStates.ComItens(estado.itens - itemEspecifico,estado.cupomAplicado,null)
                        if (novoEstado.itens.isEmpty()){
                            CarrinhoUIStates.Vazio
                        }else{
                            novoEstado
                        }
                    }else{
                        println("Esse item não existe na sua lista!")
                        estado
                    }
            }
                CarrinhoUIStates.Vazio,is CarrinhoUIStates.FinalizandoPedido,is CarrinhoUIStates.PedidoConcluido -> estado
        }
    }
        CarrinhoUIEvents.AplicarCupom -> {
            when(estado){
                is CarrinhoUIStates.ComItens -> CarrinhoUIStates.ComItens(estado.itens,true,null)
                CarrinhoUIStates.Vazio,is CarrinhoUIStates.FinalizandoPedido,is CarrinhoUIStates.PedidoConcluido -> estado
            }
        }
        CarrinhoUIEvents.FinalizarPedido ->{
            when(estado){
                is CarrinhoUIStates.ComItens -> CarrinhoUIStates.FinalizandoPedido(estado.itens,estado.cupomAplicado)
                CarrinhoUIStates.Vazio,is CarrinhoUIStates.FinalizandoPedido,is CarrinhoUIStates.PedidoConcluido ->estado
            }
        }
        CarrinhoUIEvents.PagamentoAprovado ->{
            when(estado){
                is CarrinhoUIStates.FinalizandoPedido ->{
                    if (estado.cupomAplicado){
                        val somaValores = estado.itens.sumOf { x -> x.preco }
                        val primeiroCalculo = somaValores * 0.1

                        val valorFinal = somaValores - primeiroCalculo

                        CarrinhoUIStates.PedidoConcluido(valorFinal)
                    }else{
                        CarrinhoUIStates.PedidoConcluido(estado.itens.sumOf { x -> x.preco })
                    }
                }
                CarrinhoUIStates.Vazio,is CarrinhoUIStates.ComItens,is CarrinhoUIStates.PedidoConcluido -> estado
            }
        }
        is CarrinhoUIEvents.PagamentoRecusado ->{
            when(estado){
                is CarrinhoUIStates.FinalizandoPedido -> CarrinhoUIStates.ComItens(estado.itens,estado.cupomAplicado,"Saldo insuficiente na sua conta bancária!")
                CarrinhoUIStates.Vazio,is CarrinhoUIStates.ComItens,is CarrinhoUIStates.PedidoConcluido -> estado
            }
        }
    }
}