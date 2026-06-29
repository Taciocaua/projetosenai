package br.com.senai.produtos.exception;

public class RecursoNaoEncontradoException
        extends RuntimeException{
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
