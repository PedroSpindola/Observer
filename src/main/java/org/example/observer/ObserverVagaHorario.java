package org.example.observer;

import java.time.Month;
import java.time.Year;
import java.util.Date;
import java.util.Observable;

public class ObserverVagaHorario extends Observable {

    private Integer ano;
    private Integer mes;
    private Integer dia;
    private Double horario;

    public ObserverVagaHorario(Integer ano, Integer mes, Integer dia, Double horario){
        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
        this.horario = horario;
    }
    public void avisarVaga() {
        setChanged();
        notifyObservers();
    }
    @Override
    public String toString(){
        return "Vaga{ano:" + ano+ ", mes:"+ mes + ", dia:"+dia+ ", horario:"+horario+"}";
    }


}
