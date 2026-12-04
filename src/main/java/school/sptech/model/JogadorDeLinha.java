package school.sptech.model;

import school.sptech.enums.PeDominante;
import school.sptech.enums.Posicao;

public class JogadorDeLinha extends Jogador {

    private int gols;
    private int assistencias;

    public JogadorDeLinha() {
    }

    public JogadorDeLinha(int id, String nome, int idade, String nacionalidade, int numeroCamisa, Posicao posicao, PeDominante peDominante, double valorMercado, Integer idClube,
                          int gols, int assistencias) {
        super(id, nome, idade, nacionalidade, numeroCamisa, posicao, peDominante, valorMercado, idClube);
        this.gols = gols;
        this.assistencias = assistencias;
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Gols: " + gols + " | Assistências: " + assistencias;
    }

    public int getGols() {
        return gols;
    }

    public void setGols(int gols) {
        this.gols = gols;
    }

    public int getAssistencias() {
        return assistencias;
    }

    public void setAssistencias(int assistencias) {
        this.assistencias = assistencias;
    }
}
