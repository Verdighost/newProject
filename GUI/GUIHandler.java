package GUI;

import java.awt.CardLayout;

import javax.swing.JPanel;
import javax.tools.DocumentationTool.Location;

import GUI.Constants.Cards;
import GUI.Constants.States;
import GUI.Menus.LoginMenu;
import Users.UserHandler;

public class GUIHandler {
    private Window window = new Window();

    private CardLayout layout = new CardLayout();
    private JPanel container = new JPanel(layout);

    private UserHandler userHandler;
    
    private LoginMenu loginMenu;

    public States wantedState = States.LOGIN;
    private States currentState = States.IDLE;

    public GUIHandler(){
        userHandler = new UserHandler();
        loginMenu = new LoginMenu(this, userHandler);
        container.add(loginMenu, Cards.LOGIN);
    }

    public void handleStateTransition() {
        if (wantedState != currentState) {
            switch (wantedState) {
                case LOGIN -> {
                    layout.show(container, Cards.LOGIN);
                    currentState = States.LOGIN;
                } 
                default -> {

                }
            }
        }
    }
}
