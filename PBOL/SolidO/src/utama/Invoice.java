package utama;

public class Invoice {
	private String id;
	private String jumlah;
	
	public Invoice(String id, String jumlah) {
		this.id = id;
		this.jumlah = jumlah;
	}
	
	public String getID() {
		return this.id;
	}
	
	public String getJumlah() {
		return this.jumlah;
	}
}
