package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import dao.UtilisateurDAO;
import dao.PlatDAO;
import dao.CommandeDAO;
import dao.LigneCommandeDAO;

import gui.LoginGUI;
import gui.CuisinierGUI;
import gui.ServeuseGUI;
import gui.ClientGUI;

import model.Cuisinier;
import model.Serveuse;
import model.Utilisateur;
import model.Client;

public class LoginController {

    private LoginGUI view;
    private UtilisateurDAO userDAO;

    public LoginController(LoginGUI view, UtilisateurDAO dao) {

        this.view = view;
        this.userDAO = dao;
        this.view.btnLogin.addActionListener(new LoginAction());
    }

    class LoginAction implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            String username = view.txtUsername.getText();
            String password = new String(view.txtPassword.getPassword());

            Utilisateur user = userDAO.login(username, password);

            if(user != null) {

                System.out.println("Login success: " + user.getClass().getSimpleName());

                // CUISINIER
                if(user instanceof Cuisinier) {

                    CuisinierGUI gui = new CuisinierGUI();

                    new CuisinierController(
                        gui,
                        new PlatDAO(),
                        new CommandeDAO()
                    );
                }

                // SERVEUSE
                else if(user instanceof Serveuse) {

                    ServeuseGUI gui = new ServeuseGUI();

                    new ServeuseController(
                    	    gui,
                    	    new CommandeDAO(),
                    	    new LigneCommandeDAO(),
                    	    new PlatDAO()
                    	);
                }

                // CLIENT
                else if(user instanceof Client) {

                    ClientGUI gui = new ClientGUI();

                    new ClientController(
                        gui,
                        new PlatDAO(),
                        new CommandeDAO(),
                        new LigneCommandeDAO()
                    );
                }

                view.dispose();

            } else {

                JOptionPane.showMessageDialog(
                    view,
                    "Nom utilisateur ou mot de passe incorrect"
                );
            }
        }
    }
}