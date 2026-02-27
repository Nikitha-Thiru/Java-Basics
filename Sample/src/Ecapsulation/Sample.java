package Ecapsulation;

public class Sample {
	
	//For Encapsulation we use private method to protect datas.
	private int id;
	private String name;
	
	//For the below line : Right-Click on anywhere -> goto "Source" -> Click on "Generate Getters & Setters"
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}
