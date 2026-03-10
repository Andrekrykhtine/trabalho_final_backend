package com.br.andre.exeption;

public class JaExistenteException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public JaExistenteException (String msg) {
        super(msg);
    }

}
