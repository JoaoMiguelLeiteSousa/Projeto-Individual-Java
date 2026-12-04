package school.sptech.model;

import school.sptech.enums.PeDominante;
import school.sptech.enums.Posicao;

public class Goleiro extends Jogador {

    private int defesas;
    private int jogosSemSofrerGols;

    public Goleiro() {
        setPosicao(Posicao.GOLEIRO);
    }

    public Goleiro(int id, String nome, int idade, String nacionalidade, int numeroCamisa, PeDominante peDominante, double valorMercado, Integer idClube,
                   int defesas, int jogosSemSofrerGols) {
        super(id, nome, idade, nacionalidade, numeroCamisa, Posicao.GOLEIRO, peDominante, valorMercado, idClube);
        this.defesas = defesas;
        this.jogosSemSofrerGols = jogosSemSofrerGols;
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Defesas: " + defesas + " | Sem sofrer gols: " + jogosSemSofrerGols;
    }

    public int getDefesas() {
        return defesas;
    }

    public void setDefesas(int defesas) {
        this.defesas = defesas;
    }

    public int getJogosSemSofrerGols() {
        return jogosSemSofrerGols;
    }

    public void setJogosSemSofrerGols(int jogosSemSofrerGols) {
        this.jogosSemSofrerGols = jogosSemSofrerGols;
    }
}
