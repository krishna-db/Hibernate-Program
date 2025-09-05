package hibernatemock;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Qspider {
	@Id
	private int branch_id;
	private String branch_location;
	@OneToMany(mappedBy = "qspider",cascade = CascadeType.PERSIST)
	private List<Student> student;
	
	//generate getter and setter
	public List<Student> getStudent() {
		return student;
	}
	public void setStudent(List<Student> student) {
		this.student = student;
	}
	public int getBranch_id() {
		return branch_id;
	}
	public void setBranch_id(int branch_id) {
		this.branch_id = branch_id;
	}
	public String getBranch_location() {
		return branch_location;
	}
	public void setBranch_location(String branch_location) {
		this.branch_location = branch_location;
	}
	
	//create no-arg constructor
	public Qspider() {}
	
	//create parametarised constructor
	public Qspider(int branch_id, String branch_location) {
		super();
		this.branch_id = branch_id;
		this.branch_location = branch_location;
	}
	
	@Override
	public String toString() {
		return "Qspider [branch_id=" + branch_id + ", branch_location=" + branch_location + "]";
	}
	
	
}
