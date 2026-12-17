package GUI.Menus;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;

import GUI.GUIHandler;
import GUI.Buttons.LoginButton;
import GUI.Labels.PasswordLabel;
import GUI.Labels.UsernameLabel;
import GUI.TextFields.PasswordTextField;
import GUI.TextFields.UsernameTextField;
import Users.UserHandler;
import GUI.Constants.States;

public class LoginMenu extends JPanel{
    private GUIHandler guiHandler;
    private UserHandler userHandler;

    private UsernameLabel usernameLabel;
    private UsernameTextField usernameTextField;

    private PasswordLabel passwordLabel;
    private PasswordTextField passwordTextField;

    private LoginButton loginButton;

    public LoginMenu(GUIHandler guiHandler, UserHandler userHandler){
        this.guiHandler = guiHandler;
        this.userHandler = userHandler;
        menuConfig();
        setContents();
        addContents();
    }

    private void menuConfig(){
        this.setBackground(Color.CYAN);
        this.setSize(getPreferredSize());
    }

    private void setContents(){
        usernameLabel = new UsernameLabel();
        usernameTextField = new UsernameTextField();

        passwordLabel = new PasswordLabel();
        passwordTextField = new PasswordTextField();

        loginButton = new LoginButton();
    }

    private void addContents(){
        this.add(usernameLabel);
        this.add(usernameTextField);
        this.add(passwordLabel);
        this.add(passwordTextField); 
        this.add(loginButton);  
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(1000,1000);
    }

    public void buttonSetup(){
        loginButton.addActionListener(e -> {
            String username = usernameTextField.getText();
            String password = passwordTextField.getText();
            if (userHandler.isValid(username, password)){
                guiHandler.wantedState = States.HOME;
                guiHandler.handleStateTransition();
            }
        });
    }
}
