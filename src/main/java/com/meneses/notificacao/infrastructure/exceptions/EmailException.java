package com.meneses.notificacao.infrastructure.exceptions;

public class EmailException extends RuntimeException{
    public EmailException(String mensagem){
        super(mensagem);
    }

    public EmailException(String mensage,Throwable throwable){
        super(mensage, throwable);
    }
}
