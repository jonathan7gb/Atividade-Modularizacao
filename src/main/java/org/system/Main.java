package org.system;

import org.system.service.LivroService;
import org.system.view.BibliotecaView;

public class Main {
    public static void main(String[] args) {
        BibliotecaView  view = new BibliotecaView();
        view.mostrarMenu();
    }
}