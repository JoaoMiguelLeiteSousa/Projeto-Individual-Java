package school.sptech.ui;

import school.sptech.enums.PeDominante;
import school.sptech.enums.Posicao;
import school.sptech.model.Clube;
import school.sptech.model.Goleiro;
import school.sptech.model.Jogador;
import school.sptech.model.JogadorDeLinha;
import school.sptech.repository.ClubeRepository;
import school.sptech.repository.JogadorRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PainelJogadores extends JPanel {

    private final JogadorRepository repo = new JogadorRepository();
    private final ClubeRepository clubeRepo = new ClubeRepository();

    private final JTextField txtNome = new JTextField(12);
    private final JTextField txtIdade = new JTextField(4);
    private final JTextField txtNacionalidade = new JTextField(10);
    private final JTextField txtCamisa = new JTextField(4);
    private final JComboBox<Posicao> cbPosicao = new JComboBox<>(Posicao.values());
    private final JComboBox<PeDominante> cbPe = new JComboBox<>(PeDominante.values());
    private final JTextField txtValor = new JTextField(8);
    private final JComboBox<Clube> cbClube = new JComboBox<>();
    private final JTextField txtDefesas = new JTextField("0", 4);
    private final JTextField txtJogosSemGols = new JTextField("0", 4);
    private final JTextField txtGols = new JTextField("0", 4);
    private final JTextField txtAssistencias = new JTextField("0", 4);

    private List<Jogador> jogadoresExibidos = new ArrayList<>();

    private final DefaultTableModel modeloTabela = new DefaultTableModel(
        new String[]{"Nome", "Idade", "Nacionalidade", "Camisa", "Posição", "Pé", "Valor", "Clube", "Estatísticas"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabela = new JTable(modeloTabela);

    public PainelJogadores() {
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new GridLayout(4, 6, 5, 5));
        form.add(new JLabel("Nome:"));
        form.add(txtNome);
        form.add(new JLabel("Idade:"));
        form.add(txtIdade);
        form.add(new JLabel("Nacionalidade:"));
        form.add(txtNacionalidade);

        form.add(new JLabel("Nº Camisa:"));
        form.add(txtCamisa);
        form.add(new JLabel("Posição:"));
        form.add(cbPosicao);
        form.add(new JLabel("Pé Dominante:"));
        form.add(cbPe);

        form.add(new JLabel("Valor Mercado:"));
        form.add(txtValor);
        form.add(new JLabel("Clube:"));
        form.add(cbClube);
        form.add(new JLabel("Defesas / Gols:"));
        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        p1.add(txtDefesas);
        p1.add(new JLabel("/"));
        p1.add(txtGols);
        form.add(p1);

        form.add(new JLabel("S/ Gols / Assist.:"));
        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        p2.add(txtJogosSemGols);
        p2.add(new JLabel("/"));
        p2.add(txtAssistencias);
        form.add(p2);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnListar = new JButton("Listar Todos");
        JButton btnBuscarNome = new JButton("Buscar Nome");
        JButton btnAtualizar = new JButton("Atualizar Selecionado");
        JButton btnExcluir = new JButton("Excluir Selecionado");

        botoes.add(btnAdicionar);
        botoes.add(btnListar);
        botoes.add(btnBuscarNome);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(form, BorderLayout.CENTER);
        topo.add(botoes, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabela.getSelectedRow() >= 0) {
                preencherFormulario(jogadoresExibidos.get(tabela.getSelectedRow()));
            }
        });

        btnAdicionar.addActionListener(e -> adicionar());
        btnListar.addActionListener(e -> recarregar());
        btnBuscarNome.addActionListener(e -> buscarPorNome());
        btnAtualizar.addActionListener(e -> atualizar());
        btnExcluir.addActionListener(e -> excluir());

        recarregar();
    }

    public void recarregar() {
        carregarClubes();
        listar();
    }

    private void carregarClubes() {
        cbClube.removeAllItems();
        cbClube.addItem(new Clube(0, "Sem Clube", "", ""));
        try {
            for (Clube c : clubeRepo.listar()) {
                cbClube.addItem(c);
            }
        } catch (Exception ignored) {
        }
    }

    private Jogador lerFormulario(int idExistente) {
        String nome = txtNome.getText().trim();
        int idade = Integer.parseInt(txtIdade.getText().trim());
        String nacionalidade = txtNacionalidade.getText().trim();
        int camisa = Integer.parseInt(txtCamisa.getText().trim());
        Posicao posicao = (Posicao) cbPosicao.getSelectedItem();
        PeDominante pe = (PeDominante) cbPe.getSelectedItem();
        double valor = Double.parseDouble(txtValor.getText().trim());

        Clube clubeSelecionado = (Clube) cbClube.getSelectedItem();
        Integer idClube = (clubeSelecionado != null && clubeSelecionado.getId() > 0) ? clubeSelecionado.getId() : null;

        if (posicao == Posicao.GOLEIRO) {
            int defesas = Integer.parseInt(txtDefesas.getText().trim());
            int semGols = Integer.parseInt(txtJogosSemGols.getText().trim());
            return new Goleiro(idExistente, nome, idade, nacionalidade, camisa, pe, valor, idClube, defesas, semGols);
        } else {
            int gols = Integer.parseInt(txtGols.getText().trim());
            int assist = Integer.parseInt(txtAssistencias.getText().trim());
            return new JogadorDeLinha(idExistente, nome, idade, nacionalidade, camisa, posicao, pe, valor, idClube, gols, assist);
        }
    }

    private void preencherFormulario(Jogador j) {
        txtNome.setText(j.getNome());
        txtIdade.setText(String.valueOf(j.getIdade()));
        txtNacionalidade.setText(j.getNacionalidade());
        txtCamisa.setText(String.valueOf(j.getNumeroCamisa()));
        cbPosicao.setSelectedItem(j.getPosicao());
        cbPe.setSelectedItem(j.getPeDominante());
        txtValor.setText(String.valueOf(j.getValorMercado()));

        int alvoIdClube = (j.getIdClube() != null) ? j.getIdClube() : 0;
        for (int i = 0; i < cbClube.getItemCount(); i++) {
            if (cbClube.getItemAt(i).getId() == alvoIdClube) {
                cbClube.setSelectedIndex(i);
                break;
            }
        }

        if (j instanceof Goleiro g) {
            txtDefesas.setText(String.valueOf(g.getDefesas()));
            txtJogosSemGols.setText(String.valueOf(g.getJogosSemSofrerGols()));
            txtGols.setText("0");
            txtAssistencias.setText("0");
        } else if (j instanceof JogadorDeLinha jl) {
            txtGols.setText(String.valueOf(jl.getGols()));
            txtAssistencias.setText(String.valueOf(jl.getAssistencias()));
            txtDefesas.setText("0");
            txtJogosSemGols.setText("0");
        }
    }

    private void adicionar() {
        try {
            repo.adicionar(lerFormulario(0));
            JOptionPane.showMessageDialog(this, "Jogador adicionado!");
            listar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void atualizar() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um jogador na tabela para atualizar.");
            return;
        }
        try {
            int id = jogadoresExibidos.get(linha).getId();
            repo.atualizar(lerFormulario(id));
            JOptionPane.showMessageDialog(this, "Jogador atualizado!");
            listar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void excluir() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um jogador na tabela para excluir.");
            return;
        }
        try {
            int id = jogadoresExibidos.get(linha).getId();
            repo.excluir(id);
            JOptionPane.showMessageDialog(this, "Jogador excluído!");
            listar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void buscarPorNome() {
        try {
            preencherTabela(repo.buscarPorNome(txtNome.getText().trim()));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void listar() {
        try {
            preencherTabela(repo.listar());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void preencherTabela(List<Jogador> jogadores) {
        this.jogadoresExibidos = jogadores;
        modeloTabela.setRowCount(0);

        Map<Integer, String> nomesClubes = new HashMap<>();
        try {
            for (Clube c : clubeRepo.listar()) {
                nomesClubes.put(c.getId(), c.getNome());
            }
        } catch (Exception ignored) {
        }

        for (Jogador j : jogadores) {
            String nomeClube = (j.getIdClube() != null)
                    ? nomesClubes.getOrDefault(j.getIdClube(), "Sem Clube")
                    : "Sem Clube";

            modeloTabela.addRow(new Object[]{
                j.getNome(), j.getIdade(), j.getNacionalidade(),
                j.getNumeroCamisa(), j.getPosicao(), j.getPeDominante(),
                j.getValorMercado(), nomeClube, j.getDetalhesEspecificos()
            });
        }
    }
}
