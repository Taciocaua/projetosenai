package br.com.senai.produtos.exception;

public class RegraNegocioException
extends RuntimeException{
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
