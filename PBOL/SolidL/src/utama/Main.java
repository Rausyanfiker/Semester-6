package utama;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Square r = new Square(10);
		int w = r.getWidth();
		r.setHeight(5);
		System.out.print(w*r.getHeight());
	}

}
