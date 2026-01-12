package utama;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Invoice i = new Invoice("1","20");
		SaveDB s = new SaveDB();
		
		s.Save(i);
	}

}
