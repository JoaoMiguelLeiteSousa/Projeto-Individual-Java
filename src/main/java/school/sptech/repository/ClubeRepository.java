package school.sptech.repository;

import school.sptech.database.Conexao;
import school.sptech.model.Clube;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClubeRepository {

    public void adicionar(Clube clube) throws SQLException {
        String sql = "INSERT INTO clube (nome, cidade, pais) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, clube.getNome());
            stmt.setString(2, clube.getCidade());
            stmt.setString(3, clube.getPais());
            stmt.executeUpdate();
        }
    }

    public List<Clube> listar() throws SQLException {
        List<Clube> lista = new ArrayList<>();
        String sql = "SELECT * FROM clube";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Clube(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("cidade"),
                    rs.getString("pais")
                ));
            }
        }
        return lista;
    }

    public Clube buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM clube WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Clube(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cidade"),
                        rs.getString("pais")
                    );
                }
            }
        }
        return null;
    }

    public void atualizar(Clube clube) throws SQLException {
        String sql = "UPDATE clube SET nome = ?, cidade = ?, pais = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, clube.getNome());
            stmt.setString(2, clube.getCidade());
            stmt.setString(3, clube.getPais());
            stmt.setInt(4, clube.getId());
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        if (temJogadoresVinculados(id)) {
            throw new SQLException("Não é possível excluir: clube possui jogadores vinculados.");
        }

        String sql = "DELETE FROM clube WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private boolean temJogadoresVinculados(int idClube) throws SQLException {
        String sql = "SELECT COUNT(*) FROM jogador WHERE id_clube = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idClube);
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return true;
            }
        }
        return false;
    }
}
