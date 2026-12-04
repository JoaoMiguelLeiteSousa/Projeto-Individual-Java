package school.sptech.repository;

import school.sptech.database.Conexao;
import school.sptech.enums.PeDominante;
import school.sptech.enums.Posicao;
import school.sptech.model.Goleiro;
import school.sptech.model.Jogador;
import school.sptech.model.JogadorDeLinha;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JogadorRepository {

    public void adicionar(Jogador jogador) throws SQLException {
        String sql = "INSERT INTO jogador (nome, idade, nacionalidade, numero_camisa, posicao, pe_dominante, " +
                     "valor_mercado, id_clube, defesas, jogos_sem_sofrer_gols, gols, assistencias) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            preencherStatement(stmt, jogador);
            stmt.executeUpdate();
        }
    }

    public List<Jogador> listar() throws SQLException {
        List<Jogador> lista = new ArrayList<>();
        String sql = "SELECT * FROM jogador";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(criarJogador(rs));
            }
        }
        return lista;
    }

    public Jogador buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM jogador WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return criarJogador(rs);
                }
            }
        }
        return null;
    }

    public List<Jogador> buscarPorNome(String nome) throws SQLException {
        List<Jogador> lista = new ArrayList<>();
        String sql = "SELECT * FROM jogador WHERE nome LIKE ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nome + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(criarJogador(rs));
                }
            }
        }
        return lista;
    }

    public void atualizar(Jogador jogador) throws SQLException {
        String sql = "UPDATE jogador SET nome = ?, idade = ?, nacionalidade = ?, numero_camisa = ?, " +
                     "posicao = ?, pe_dominante = ?, valor_mercado = ?, id_clube = ?, " +
                     "defesas = ?, jogos_sem_sofrer_gols = ?, gols = ?, assistencias = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            preencherStatement(stmt, jogador);
            stmt.setInt(13, jogador.getId());
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM jogador WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private void preencherStatement(PreparedStatement stmt, Jogador jogador) throws SQLException {
        stmt.setString(1, jogador.getNome());
        stmt.setInt(2, jogador.getIdade());
        stmt.setString(3, jogador.getNacionalidade());
        stmt.setInt(4, jogador.getNumeroCamisa());
        stmt.setString(5, jogador.getPosicao().name());
        stmt.setString(6, jogador.getPeDominante().name());
        stmt.setDouble(7, jogador.getValorMercado());

        if (jogador.getIdClube() != null) {
            stmt.setInt(8, jogador.getIdClube());
        } else {
            stmt.setNull(8, Types.INTEGER);
        }

        if (jogador instanceof Goleiro g) {
            stmt.setInt(9, g.getDefesas());
            stmt.setInt(10, g.getJogosSemSofrerGols());
            stmt.setInt(11, 0);
            stmt.setInt(12, 0);
        } else if (jogador instanceof JogadorDeLinha jl) {
            stmt.setInt(9, 0);
            stmt.setInt(10, 0);
            stmt.setInt(11, jl.getGols());
            stmt.setInt(12, jl.getAssistencias());
        }
    }

    private Jogador criarJogador(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        int idade = rs.getInt("idade");
        String nacionalidade = rs.getString("nacionalidade");
        int numeroCamisa = rs.getInt("numero_camisa");
        Posicao posicao = Posicao.valueOf(rs.getString("posicao"));
        PeDominante peDominante = PeDominante.valueOf(rs.getString("pe_dominante"));
        double valorMercado = rs.getDouble("valor_mercado");

        int idClubeDb = rs.getInt("id_clube");
        Integer idClube = rs.wasNull() ? null : idClubeDb;

        if (posicao == Posicao.GOLEIRO) {
            return new Goleiro(id, nome, idade, nacionalidade, numeroCamisa, peDominante,
                    valorMercado, idClube, rs.getInt("defesas"), rs.getInt("jogos_sem_sofrer_gols"));
        } else {
            return new JogadorDeLinha(id, nome, idade, nacionalidade, numeroCamisa, posicao,
                    peDominante, valorMercado, idClube, rs.getInt("gols"), rs.getInt("assistencias"));
        }
    }
}
