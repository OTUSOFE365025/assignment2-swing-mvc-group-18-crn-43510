import javax.swing.JOptionPane;
 
public class Controller {
	 private Model model;
	 private View view;
	 
	 public Controller(Model m, View v) {
	  this.model = m;
	  this.view = v;
	 }
	 
	 public void productScanned(String upc ,String name,  double price){
		model.addItem(upc, name, price);
		view.updateDisplay(model.getItems(), model.getSubtotal());
	 }

	 public void setView(View view){
		this.view = view;
	 }
}
