import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Procedural World");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JTabbedPane tabs = new JTabbedPane();
            String[] noms = {"Suites", "Listes", "Relief", "Arbres", "Monde"};
            for (int i=0;i<noms.length;i++) tabs.addTab(noms[i], new Rendu(i));
            f.add(tabs); f.setSize(1000,650); f.setLocationRelativeTo(null); f.setVisible(true);
        });
    }
}
