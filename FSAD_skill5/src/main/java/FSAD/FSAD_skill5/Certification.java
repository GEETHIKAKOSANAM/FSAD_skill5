package FSAD.FSAD_skill5;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Certification {
	@Value("101")
	int id;
	@Value("aws")
	String name;
	@Value("2026")
	int date;
	
	//default constructor

	public Certification() {
		
	}
	
	
	//constructor with field

	public Certification(int id, String name, int date) {
		super();
		this.id = id;
		this.name = name;
		this.date = date;
	}

//tostring method
	@Override
	public String toString() {
		return "Certification [id=" + id + ", name=" + name + ", date=" + date + "]";
	}
	
	
	
	

}
