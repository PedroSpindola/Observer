package org.example.observer;

import java.util.Observable;
import java.util.Observer;

public class Clientes implements Observer {

    private String nome;
    private String ultNotificacao;

    public Clientes(String nome){
        this.nome = nome;
    }

    public void setUltNotificacao(String ultNotificacao) {
        this.ultNotificacao = ultNotificacao;
    }
    public String getUltNotificacao() {
        return ultNotificacao;
    }
    public void addInteresseVaga(ObserverVagaHorario interesse){
        interesse.addObserver(this);
    }


    @Override
    public void update(Observable vaga, Object arg) {
        this.ultNotificacao = this.nome+ ", vaga liberada:"+ vaga.toString();
    }
}
