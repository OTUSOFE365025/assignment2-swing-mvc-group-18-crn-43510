// This window emulates the scanning of an item. Every time the buttom is pressed
// it will send a notification of a UPC code

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.io.*;
import java.util.*;
import javax.swing.JButton;
import javax.swing.JFrame;

import javax.swing.JPanel;


public class Scanner {
	// Scanner uses Swing framework to create a UPC code
	private JFrame frame;
	private JPanel scannerPanel;
	private JButton scanButton;
	private List<String[]> products = new ArrayList<>();
    private Random random = new Random();
    private Controller controller;

	 public Scanner(Controller controller) {
		this.controller = controller;
		loadProducts();
		
		  frame = new JFrame("Scanner");
		  frame.getContentPane().setLayout(new BorderLayout());
		  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		  frame.setSize(100, 100);
		  frame.setLocation(300,50);
		  frame.setVisible(true);
		  
		  
		  // Create UI elements
		  scanButton = new JButton("Scan");
		  scannerPanel = new JPanel();
		  
		  // Add UI element to frame
		  scannerPanel.add(scanButton);
		  frame.getContentPane().add(scannerPanel);
		  
		  scanButton.addActionListener(e -> generateUPC());
	 }
	
	private void loadProducts(){
		try (BufferedReader br = new BufferedReader(new FileReader("SwingMVC\\src\\products.txt"))){
			String line;
			while ((line = br.readLine()) != null) {
				String[] parts = line.split(" ");
				if (parts.length == 3){
					products.add(parts);
				}
			}
		}catch(IOException e){
			e.printStackTrace();
		}
	}

	public ActionListener getScanAction(){
		return new ActionListener() {
			public void actionPerformed(ActionEvent e){
				if(products.isEmpty()) return;

				String[] product = products.get(random.nextInt(products.size()));
				String upc = product[0];
				String name = product[1];
				double price = Double.parseDouble(product[2]);

				controller.productScanned(upc,name,price);
			}
		};
	}

	private int generateUPC() {
		int upcCode = 12345; 
		System.out.println(upcCode);
		return upcCode;
	}

	public JFrame getFrame() {
		return frame;
	}

	public void setFrame(JFrame frame) {
		this.frame = frame;
	}

	public JPanel getScannerPanel() {
		return scannerPanel;
	}

	public void setScannerPanel(JPanel scannerPanel) {
		this.scannerPanel = scannerPanel;
	}

	public JButton getScanButton() {
		return scanButton;
	}

	public void setScanButton(JButton scanButton) {
		this.scanButton = scanButton;
	}	 
	 

}
