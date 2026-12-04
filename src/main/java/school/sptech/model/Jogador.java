package school.sptech.model;

import school.sptech.enums.PeDominante;
import school.sptech.enums.Posicao;

public abstract class Jogador {

    private int id;
    private String nome;
    private int idade;
    private String nacionalidade;
    private int numeroCamisa;
    private Posicao posicao;
    private PeDominante peDominante;
    private double valorMercado;
    private Integer idClube;

    public Jogador() {
    }

    public Jogador(int id, String nome, int idade, String nacionalidade, int numeroCamisa, Posicao posicao, PeDominante peDominante, double valorMercado, Integer idClube) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.nacionalidade = nacionalidade;
        this.numeroCamisa = numeroCamisa;
        this.posicao = posicao;
        this.peDominante = peDominante;
        this.valorMercado = valorMercado;
        this.idClube = idClube;
    }

    public abstract String getDetalhesEspecificos();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getNumeroCamisa() {
        return numeroCamisa;
    }

    public void setNumeroCamisa(int numeroCamisa) {
        this.numeroCamisa = numeroCamisa;
    }

    public Posicao getPosicao() {
        return posicao;
    }

    public void setPosicao(Posicao posicao) {
        this.posicao = posicao;
    }

    public PeDominante getPeDominante() {
        return peDominante;
    }

    public void setPeDominante(PeDominante peDominante) {
        this.peDominante = peDominante;
    }

    public double getValorMercado() {
        return valorMercado;
    }

    public void setValorMercado(double valorMercado) {
        this.valorMercado = valorMercado;
    }

    public Integer getIdClube() {
        return idClube;
    }

    public void setIdClube(Integer idClube) {
        this.idClube = idClube;
    }
}
