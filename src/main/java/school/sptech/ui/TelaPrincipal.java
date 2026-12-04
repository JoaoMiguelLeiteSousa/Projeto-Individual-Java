package school.sptech.ui;

import javax.swing.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("Football Manager");
        setSize(900, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        PainelJogadores painelJogadores = new PainelJogadores();
        PainelClubes painelClubes = new PainelClubes();

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Jogadores", painelJogadores);
        abas.addTab("Clubes", painelClubes);

        abas.addChangeListener(e -> {
            if (abas.getSelectedIndex() == 0) {
                painelJogadores.recarregar();
            }
        });

        add(abas);
    }
}
