package com.tecdes.lanchonete;

import javax.swing.SwingUtilities;

import main.java.com.tecdes.lanchonete.view.FormTeste;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormTeste().setVisible(true));
    }
}