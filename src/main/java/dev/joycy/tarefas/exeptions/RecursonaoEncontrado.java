package dev.joycy.tarefas.exeptions;

public class RecursonaoEncontrado extends RuntimeException{
    public RecursonaoEncontrado(String mensagem){
        super(mensagem);
    }
}
