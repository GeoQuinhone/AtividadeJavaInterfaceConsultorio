package alun.geovane;

import alun.geovane.gui.ConsultorioGui;
import alun.geovane.service.ConsultorioService;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConsultorioGui(new ConsultorioService()).setVisible(true));
    }
}
