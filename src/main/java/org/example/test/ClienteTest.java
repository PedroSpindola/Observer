package org.example.test;

import org.example.observer.Clientes;
import org.example.observer.ObserverVagaHorario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest {

    @Test
    public void deveNotificarCliente(){
        Clientes clientes = new Clientes("Cliente1");
        ObserverVagaHorario vagaHorario = new ObserverVagaHorario(2026, 5,12,20.0);
        clientes.addInteresseVaga(vagaHorario);
        vagaHorario.avisarVaga();
        assertEquals("Cliente1, vaga liberada:Vaga{ano:2026, mes:5, dia:12, horario:20.0}", clientes.getUltNotificacao() );
    }
    @Test
    public void deveNotificarClientes(){
        Clientes clientes1 = new Clientes("Cliente1");
        Clientes clientes2 = new Clientes("Cliente2");
        ObserverVagaHorario vagaHorario = new ObserverVagaHorario(2026, 5,12,20.0);
        clientes1.addInteresseVaga(vagaHorario);
        clientes2.addInteresseVaga(vagaHorario);
        vagaHorario.avisarVaga();
        assertEquals("Cliente1, vaga liberada:Vaga{ano:2026, mes:5, dia:12, horario:20.0}", clientes1.getUltNotificacao());
        assertEquals("Cliente2, vaga liberada:Vaga{ano:2026, mes:5, dia:12, horario:20.0}", clientes2.getUltNotificacao());
    }
    @Test
    public void naoDeveNotificarCliente(){
        Clientes clientes = new Clientes("Cliente1");
        ObserverVagaHorario vagaHorario = new ObserverVagaHorario(2026, 5,12,20.0);
        vagaHorario.avisarVaga();
        assertEquals(null, clientes.getUltNotificacao() );
    }
    @Test
    public void deveNotificarClientesDaVagaA(){
        Clientes clientes = new Clientes("Cliente1");
        Clientes clientes1 = new Clientes("Clientes2");
        ObserverVagaHorario vagaHorarioA = new ObserverVagaHorario(2026, 5,12,20.0);
        ObserverVagaHorario vagaHorarioB = new ObserverVagaHorario(2026, 5,11,20.0);
        clientes.addInteresseVaga(vagaHorarioA);
        clientes1.addInteresseVaga(vagaHorarioB);
        vagaHorarioA.avisarVaga();
        assertEquals("Cliente1, vaga liberada:Vaga{ano:2026, mes:5, dia:12, horario:20.0}", clientes.getUltNotificacao());
        assertEquals(null, clientes1.getUltNotificacao() );
    }
}
