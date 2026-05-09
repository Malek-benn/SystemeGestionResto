package main;

import gui.LoginGUI;
import controller.LoginController;
import dao.UtilisateurDAO;

public class TestSystemeGestionResto {

    public static void main(String[] args) {

        LoginGUI view = new LoginGUI();

        new LoginController(
            view,
            new UtilisateurDAO()
        );
    }
}