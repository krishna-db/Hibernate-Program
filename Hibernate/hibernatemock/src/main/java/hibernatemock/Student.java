package hibernatemock;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Student {
	@Id
	private int student_id;
	private String student_name;
	private long student_phno;
	@ManyToOne
	@JoinColumn
	private Qspider qspider;
	
	//generate getter and setter
	public Qspider getQspider() {
		return qspider;
	}
	public void setQspider(Qspider qspider) {
		this.qspider = qspider;
	}
	public int getStudent_id() {
		return student_id;
	}
	public void setStudent_id(int student_id) {
		this.student_id = student_id;
	}
	public String getStudent_name() {
		return student_name;
	}
	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}
	public long getStudent_phno() {
		return student_phno;
	}
	public void setStudent_phno(long student_phno) {
		this.student_phno = student_phno;
	}
	
	//create no-arg constructor
	public Student() {}

	//create parametarised constructor
	public Student(int student_id, String student_name, long student_phno) {
		super();
		this.student_id = student_id;
		this.student_name = student_name;
		this.student_phno = student_phno;
	}
	
	@Override
	public String toString() {
		return "Student [student_id=" + student_id + ", student_name=" + student_name + ", student_phno=" + student_phno
				+ "]";
	}
	
}
