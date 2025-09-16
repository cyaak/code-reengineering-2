package id.ac.binus.solutions.mahasiswa;

public class Kuliah {
	private String mataKuliah;
	private int sks;
	private int nilai;
	public Kuliah(String matakuliah, int sks, int nilai) {
		super();
		this.mataKuliah = matakuliah;
		this.sks = sks;
		this.nilai = nilai;
	}
	public String getMatakuliah() {
		return mataKuliah;
	}
	public int getSks() {
		return sks;
	}
	public int getNilai() {
		return nilai;
	}
	
	
}
