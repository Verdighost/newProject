package GUI.TextFields;

import java.awt.Rectangle;

import javax.swing.JTextField;

public class UsernameTextField extends JTextField{
    public UsernameTextField() {
        this.setText("");
        this.setBounds(getBounds());
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(200, 200, 100, 10);
    }
}
