package GUI.TextFields;

import java.awt.Rectangle;

import javax.swing.JTextField;

public class PasswordTextField extends JTextField{
    public PasswordTextField() {
        this.setText("");
        this.setBounds(getBounds());
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(100, 40, 50, 10);
    }
}
