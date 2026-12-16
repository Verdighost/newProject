package GUI;

import java.awt.CardLayout;

import javax.swing.JPanel;

import GUI.Buttons.LoginButton;
import GUI.Constants.Cards;
import GUI.Labels.PasswordLabel;
import GUI.Labels.UsernameLabel;
import GUI.Menus.HomeMenu;
import GUI.Menus.LoginMenu;
import GUI.TextFields.PasswordTextField;
import GUI.TextFields.UsernameTextField;
import Users.UserHandler;

public class GUIHandler {
    private Window window = new Window();

    private CardLayout layout = new CardLayout();
    private JPanel container = new JPanel(layout);
    
    private LoginMenu loginMenu;
    private UsernameLabel usernameLabel;
    private UsernameTextField usernameTextField;
    private PasswordLabel passwordLabel;
    private PasswordTextField passwordTextField;
    private LoginButton loginButton;

    private HomeMenu homeMenu;

    private UserHandler userHandler;


    public GUIHandler() {
        userHandler = new UserHandler();
        labelSetup();
        fieldSetup();
        buttonSetup();
        menuSetup();
        cardSetup();
        frame();
    }

    private void labelSetup() {
        usernameLabel = new UsernameLabel();
        passwordLabel = new PasswordLabel();
    }

    private void fieldSetup() {
        usernameTextField = new UsernameTextField();
        passwordTextField = new PasswordTextField();
    }

    private void buttonSetup() {
        loginButton = new LoginButton();
        loginButton.addActionListener(e -> {
            String username = usernameTextField.getText();
            String password = passwordTextField.getText();
            if (userHandler.isValid(username, password)){
                layout.show(container, Cards.HOME);
            }
        });
    }

    private void menuSetup() {
        loginMenu = new LoginMenu();
        loginMenu.add(usernameLabel);
        loginMenu.add(usernameTextField);
        loginMenu.add(passwordLabel);
        loginMenu.add(passwordTextField);
        loginMenu.add(loginButton);

        homeMenu = new HomeMenu();
    }

    private void cardSetup() {
        container.add(loginMenu, Cards.LOGIN);
        container.add(homeMenu, Cards.HOME);
    }

    private void frame(){
        window.add(container);
        window.setVisible(true);
    }

}
