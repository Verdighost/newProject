package GUI;

import java.awt.Dimension;

import javax.swing.JFrame;

public class Window extends JFrame{
    public Window(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(getPreferredSize());
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(2000, 1000);
    }
}
