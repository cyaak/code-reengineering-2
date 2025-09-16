package id.ac.binus.solutions.mahasiswa;

import java.util.List;

public class Mahasiswa {
	int max = 5;
	private String nim;
    private String nama;
    private List<Kuliah> KuliahList;
	public Mahasiswa(int max, String nim, String nama, List<Kuliah> mataKuliahList) {
		super();
		this.max = max;
		this.nim = nim;
		this.nama = nama;
		this.KuliahList = mataKuliahList;
	}
	public int getMax() {
		return max;
	}
	public String getNim() {
		return nim;
	}
	public String getNama() {
		return nama;
	}
	public List<Kuliah> getKuliahList() {
		return KuliahList;
	}
	
	public float hitungIPK() {
	    int totalNilai = 0;
	    int totalSks = 0;

	    for (Kuliah kuliah : KuliahList) {
	        totalNilai += kuliah.getNilai();
	        totalSks += kuliah.getSks();
	    }

	    if (totalSks == 0) {
	        return 0;
	    }
	    
	    return (float) totalNilai / totalSks;
	}
	
	public void tambahKuliah(Kuliah kuliah) {
        KuliahList.add(kuliah);
    }
	
	public void showAllMahasiswa() {
		
		if(this.getKuliahList() == null) {
			System.out.println("data belum terisi!");
		}
		else {
			System.out.println("berikut adalah data mahasiswa:");
			System.out.println(nim + " - " + nama);
	        System.out.println("IPK: " + hitungIPK());
	        for (Kuliah kuliah : KuliahList) {
	            System.out.println(kuliah);
		}
        
        }
    }
	
    
}
	
