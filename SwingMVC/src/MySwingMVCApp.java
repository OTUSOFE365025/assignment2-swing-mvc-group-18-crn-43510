import javax.jws.WebParam.Mode;

public class MySwingMVCApp {

	public static void main(String[] args) {
		Model model = new Model();

        Controller controller = new Controller(model, null);
        Scanner scanner = new Scanner(controller);
		View view = new View(controller, scanner);
		controller.setView(view);
        view.setVisible(true);
	}

}
