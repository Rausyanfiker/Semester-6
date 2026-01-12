package Utama;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book b = new Book("Judul", "Penulis", "ABC DEF GHIJ");
		Cetak c = new Cetak();
		
		c.print(b);
	}
}
