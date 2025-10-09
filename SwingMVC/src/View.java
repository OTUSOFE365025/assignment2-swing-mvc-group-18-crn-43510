import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.util.List;


public class View extends JFrame{
	// View uses Swing framework to display UI to user
	 
	 private JTextArea displayArea;
	 private JLabel subtotalLabel;
	 
	 public View(Controller controller,Scanner scanner) {
		super("Cash register");
		setSize(400,400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JButton scanButton = new JButton("Scan");
		scanButton.addActionListener(scanner.getScanAction());

		displayArea = new JTextArea();
		displayArea.setEditable(false);
		subtotalLabel = new JLabel("Subtotal: $0.00");

		add(scanButton, BorderLayout.NORTH);
		add(new JScrollPane(displayArea), BorderLayout.CENTER);
		add(subtotalLabel,BorderLayout.SOUTH);
	 }

	 public void updateDisplay(List<String[]> items, double subtotal){
		displayArea.setText("");
		for (String[] item : items){
			displayArea.append(item[1] + " - $" + item[2] + "\n");
		}
		subtotalLabel.setText("Subtotal: $" + String.format("%.2f", subtotal));
	 } 
}
