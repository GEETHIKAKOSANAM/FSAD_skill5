package FSAD.FSAD_skill5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
    @Value("1")
	int id;
    @Value("Geethika")
	String name;
    @Value("Female")
    String gender;
	
	@Autowired
	Certification certication;
	//default constructor

	public Student() {
		
	}
	
	//setters-getters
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

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Certification getCertication() {
		return certication;
	}

	public void setCertication(Certification certication) {
		this.certication = certication;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", gender=" + gender + ", certication=" + certication + "]";
	}
	
	
	
	
	
	
}
