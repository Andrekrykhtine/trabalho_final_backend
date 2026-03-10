package com.br.andre.handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.br.andre.exeption.GeneroNaoEncontradoException;
import com.br.andre.exeption.JaExistenteException;
import com.br.andre.exeption.NaoEncontradoException;



@ControllerAdvice 
public class ExceptionHandlers {
	@ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    @ExceptionHandler(JaExistenteException.class)
    public String jaExistente(JaExistenteException ex) {
        return ex.getMessage();
    }
	
	@ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    @ExceptionHandler(NaoEncontradoException.class)
    public String naoEncontrado(NaoEncontradoException ex) {
        return ex.getMessage();
    }
	
	@ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    @ExceptionHandler(GeneroNaoEncontradoException.class)
    public String generoNaoEncontrado(GeneroNaoEncontradoException ex) {
        return ex.getMessage();
    }
	
	@ResponseStatus(HttpStatus.NOT_FOUND)
	@ResponseBody
	@ExceptionHandler(Exception.class)
	public String excecaoGeral(Exception ex) {
		return ex.getMessage();
	}
}
