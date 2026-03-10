package com.br.andre.exeption;

public class GeneroNaoEncontradoException extends RuntimeException {
	 private static final long serialVersionUID = 1L;
    public GeneroNaoEncontradoException(String message) {
        super(message);
    }
}