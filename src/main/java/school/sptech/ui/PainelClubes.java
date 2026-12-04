package school.sptech.ui;

import school.sptech.model.Clube;
import school.sptech.repository.ClubeRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PainelClubes extends JPanel {

    private final ClubeRepository repo = new ClubeRepository();

    private final JTextField txtNome = new JTextField(12);
    private final JTextField txtCidade = new JTextField(10);
    private final JTextField txtPais = new JTextField(10);

    private List<Clube> clubesExibidos = new ArrayList<>();

    private final DefaultTableModel modeloTabela = new DefaultTableModel(
        new String[]{"Nome", "Cidade", "País"}, 0
    )

    {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabela = new JTable(modeloTabela);

    public PainelClubes() {
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Nome:"));
        form.add(txtNome);
        form.add(new JLabel("Cidade:"));
        form.add(txtCidade);
        form.add(new JLabel("País:"));
        form.add(txtPais);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnListar = new JButton("Listar Todos");
        JButton btnAtualizar = new JButton("Atualizar Selecionado");
        JButton btnExcluir = new JButton("Excluir Selecionado");

        botoes.add(btnAdicionar);
        botoes.add(btnListar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(form, BorderLayout.CENTER);
        topo.add(botoes, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabela.getSelectedRow() >= 0) {
                Clube c = clubesExibidos.get(tabela.getSelectedRow());
                txtNome.setText(c.getNome());
                txtCidade.setText(c.getCidade());
                txtPais.setText(c.getPais());
            }
        });

        btnAdicionar.addActionListener(e -> adicionar());
        btnListar.addActionListener(e -> listar());
        btnAtualizar.addActionListener(e -> atualizar());
        btnExcluir.addActionListener(e -> excluir());

        listar();
    }

    private void adicionar() {
        try {
            Clube c = new Clube(0, txtNome.getText().trim(), txtCidade.getText().trim(), txtPais.getText().trim());
            repo.adicionar(c);
            JOptionPane.showMessageDialog(this, "Clube adicionado!");
            listar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void atualizar() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um clube na tabela para atualizar.");
            return;
        }
        try {
            int id = clubesExibidos.get(linha).getId();
            Clube c = new Clube(id, txtNome.getText().trim(), txtCidade.getText().trim(), txtPais.getText().trim());
            repo.atualizar(c);
            JOptionPane.showMessageDialog(this, "Clube atualizado!");
            listar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void excluir() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um clube na tabela para excluir.");
            return;
        }

        try {
            int id = clubesExibidos.get(linha).getId();
            repo.excluir(id);
            JOptionPane.showMessageDialog(this, "Clube excluído!");
            listar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void listar() {
        try {
            clubesExibidos = repo.listar();
            modeloTabela.setRowCount(0);
            for (Clube c : clubesExibidos) {
                modeloTabela.addRow(new Object[]{c.getNome(), c.getCidade(), c.getPais()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
