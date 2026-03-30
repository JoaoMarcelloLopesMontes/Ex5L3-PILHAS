package view;

import javax.swing.JOptionPane;

import controller.HistoricoController;
import pilhastring.PilhaString;

public class Main {

    public static void main(String[] args) {

        PilhaString historico = new PilhaString();
        HistoricoController h = new HistoricoController();

        int opc = 0;

        do {
            String menu = JOptionPane.showInputDialog(
                    "1 - Inserir site\n" +
                    "2 - Remover último\n" +
                    "3 - Consultar último\n" +
                    "9 - Sair");

            if (menu == null) break;

            opc = Integer.parseInt(menu);

            try {
                switch (opc) {
                    case 1:
                        String site = JOptionPane.showInputDialog("Digite o site:");
                        h.inserir(historico, site);
                        break;

                    case 2:
                        JOptionPane.showMessageDialog(null,"Removido: " + h.remover(historico));
                        break;

                    case 3:
                        JOptionPane.showMessageDialog(null,"Último: " + h.consultar(historico));
                        break;
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }

        } while (opc != 9);
    }
}