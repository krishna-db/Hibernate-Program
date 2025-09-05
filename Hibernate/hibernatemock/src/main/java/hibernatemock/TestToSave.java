package hibernatemock;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToSave {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("krishna");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Qspider qs2 = new Qspider(302,"banglore");
		
		Student stu1 = new Student(14,"Radha", 62958930);
		Student stu2 = new Student(15,"Subhadra", 62959085);
		Student stu3 = new Student(16,"Draupadi", 62955689);
		
		stu1.setQspider(qs2);
		stu2.setQspider(qs2);
		stu3.setQspider(qs2);
		qs2.setStudent(Arrays.asList(stu1,stu2,stu3));
		
		et.begin();
		em.persist(qs2);
		et.commit();
	}
	
}
