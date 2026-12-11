// package AddForm;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class DevelopmentProject extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
                    try {
                        DevelopmentProject frame = new DevelopmentProject();
                        frame.setVisible(true);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
	}

	/**
	 * Create the frame.
	 */
	public DevelopmentProject() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

	txtTextField1 = new JTextField();
	txtTextField1.setEditable(true);
	txtTextField1.setBounds(0, 0, 10, 10);
	txtTextField1Field1.setText("Testing testing 123");

	}

//-------------------HELPER METHODS---------------------;

	public static void loadRecord(){
		
	}

	public static void addRecord(){

	}

	public static void displayRecord(){
		
		int total = 0;
		double average = 0.0;
	}

}
