package GUI.Labels;

import java.awt.Font;
import java.awt.Rectangle;

import javax.swing.JLabel;

public class UsernameLabel extends JLabel{
    public UsernameLabel() {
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
        return new Rectangle(20,20,50,10);
    }

    @Override
    public String getText() {
        return "Username";
    }
}
