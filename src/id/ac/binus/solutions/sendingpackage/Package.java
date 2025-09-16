package id.ac.binus.solutions.sendingpackage;

public class Package {
	private String type;
    private double weight;
    private String description;
	public Package(String type, double weight, String description) {
		super();
		this.type = type;
		this.weight = weight;
		this.description = description;
	}
	public String getType() {
		return type;
	}
	public double getWeight() {
		return weight;
	}
	public String getDescription() {
		return description;
	}
    
}
