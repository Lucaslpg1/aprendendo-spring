package com.javanauta.aprendendospring.infrastructure.exceptions;

public class ResourceNotFundExeception extends RuntimeException{

    public ResourceNotFundExeception(String mensagem){
        super(mensagem);
    }

    public ResourceNotFundExeception(String mensagem, Throwable throwable){
        super(mensagem,throwable);
    }
}
