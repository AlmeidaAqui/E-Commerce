/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gabriel.ecommerce.view;

/**
 *
 * @author gabriel-almeida
 */

import br.com.gabriel.ecommerce.model.Carrinho;

public class CarrinhoView {

    public void exibir(Carrinho carrinho) {
        carrinho.listarProdutos();
    }

    public void solicitarRemocao() {
        System.out.print("Número do item a remover: ");
    }

    public void solicitarQuantidade() {
        System.out.print("Quantidade: ");
    }
}
