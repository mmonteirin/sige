package service;

import estrutura.ListaGenerica;
import model.Evento;
import model.Participante;

import java.time.LocalDateTime;

public class Relatorio {

    public static void relatorioParticipantes(ListaGenerica<Participante> participantes) {
        System.out.println("\n========================================");
        System.out.println("     RELATÓRIO DE PARTICIPANTES");
        System.out.println("========================================");
        if (participantes.estaVazia()) {
            System.out.println("Nenhum participante cadastrado.");
        } else {
            for (int i = 0; i < participantes.tamanho(); i++) {
                Participante p = participantes.obter(i);
                System.out.println((i + 1) + ". " + p);
                System.out.println("   Eventos inscritos: " + p.getEventosInscritos().tamanho());
            }
        }
        System.out.println("Total: " + participantes.tamanho() + " participante(s).");
        System.out.println("========================================\n");
    }

    public static void relatorioFinanceiro(ListaGenerica<Evento> eventos) {
        System.out.println("\n========================================");
        System.out.println("       RELATÓRIO FINANCEIRO");
        System.out.println("========================================");
        int totalIngressos = 0;
        for (int i = 0; i < eventos.tamanho(); i++) {
            Evento e = eventos.obter(i);
            int qtd = e.getParticipantes().tamanho();
            System.out.printf("Evento: %-30s | Ingressos: %d%n", e.getTitulo(), qtd);
            totalIngressos += qtd;
        }
        System.out.println("----------------------------------------");
        System.out.println("Total de ingressos emitidos: " + totalIngressos);
        System.out.println("========================================\n");
    }

    public static void relatorioEventos(ListaGenerica<Evento> eventos) {
        System.out.println("\n========================================");
        System.out.println("        RELATÓRIO DE EVENTOS");
        System.out.println("========================================");
        LocalDateTime agora = LocalDateTime.now();

        System.out.println("--- Eventos Futuros ---");
        boolean temFuturo = false;
        for (int i = 0; i < eventos.tamanho(); i++) {
            Evento e = eventos.obter(i);
            if (e.getDataHora().isAfter(agora)) {
                System.out.println("  " + e);
                temFuturo = true;
            }
        }
        if (!temFuturo) System.out.println("  Nenhum evento futuro.");

        System.out.println("\n--- Eventos Lotados ---");
        boolean temLotado = false;
        for (int i = 0; i < eventos.tamanho(); i++) {
            Evento e = eventos.obter(i);
            if (e.isLotado()) {
                System.out.println("  " + e);
                temLotado = true;
            }
        }
        if (!temLotado) System.out.println("  Nenhum evento lotado.");
        System.out.println("========================================\n");
    }
}
