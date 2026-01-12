package utama;

public class SaveFile implements InvoiceSave {
	@Override
	public void Save(Invoice i) {
		System.out.println("Save to file");
	}
}
