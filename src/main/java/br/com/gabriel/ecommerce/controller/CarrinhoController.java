/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gabriel.ecommerce.controller;

/**
 *
 * @author gabriel-almeida
 */

import br.com.gabriel.ecommerce.model.Produto;
import br.com.gabriel.ecommerce.model.Carrinho;
import br.com.gabriel.ecommerce.excessoes.EstoqueInsuficienteException;
import br.com.gabriel.ecommerce.excessoes.ItemNaoEncontradoException;
import br.com.gabriel.ecommerce.repositorio.Persistencia;

public class CarrinhoController {

    private final Carrinho carrinho;

    public CarrinhoController(Carrinho carrinho) {
        this.carrinho = carrinho;
    }

    public void adicionarProduto(Produto produto, int quantidade)
            throws EstoqueInsuficienteException {

        carrinho.adicionar(produto, quantidade);
        Persistencia.salvarCarrinho(carrinho);
    }

    public void removerProduto(int posicao)
            throws ItemNaoEncontradoException {

        carrinho.remover(posicao);
        Persistencia.salvarCarrinho(carrinho);
    }

    public Carrinho getCarrinho() {
        return carrinho;
    }
}
