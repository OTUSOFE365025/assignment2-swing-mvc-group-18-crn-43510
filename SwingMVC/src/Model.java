import java.util.ArrayList;
import java.util.List;

import javax.jws.WebParam.Mode;
public class Model {
	 private List<String[]> scanneditems = new ArrayList<>();
	 private double subtotal = 0.0;


	 public Model() { 

	 }
	 public void addItem(String upc, String name, double price){
		scanneditems.add(new String[]{upc,name,String.format("%.2f", price)});
		subtotal += price;
	 }

	 public List<String[]> getItems(){
		return scanneditems;
	 }

	 public double getSubtotal() {
		return subtotal;
	 }
	 
}
