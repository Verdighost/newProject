package GUI.Labels;

import java.awt.Font;
import java.awt.Rectangle;

import javax.swing.JLabel;

public class PasswordLabel extends JLabel{
    public PasswordLabel() {
        this.setText(getText());
        this.setFont(getFont());
        this.setBounds(getBounds());
    }

    @Override
    public Font getFont() {
        return new Font("Arial", Font.PLAIN, 12);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(100, 100,50,10);
    }

    @Override
    public String getText() {
        return "Password";
    }
}