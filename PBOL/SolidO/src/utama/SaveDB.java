package utama;

public class SaveDB implements InvoiceSave{
	@Override
	public void Save(Invoice i) {
		System.out.println("Save to database");
	}
}
