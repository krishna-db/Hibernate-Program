package hibernatemock;

import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class TestToFind {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("krishna");
		EntityManager em = emf.createEntityManager();
		
		Scanner sc = new Scanner(System.in);
		Query query= em.createQuery("select qs from Qspider qs where branch_id=?1");
		query.setParameter(1,sc.nextInt());
		
		List<Qspider> student = query.getResultList();
		for(Qspider qs : student ) {
			System.out.println(qs.getStudent());
		}
		sc.close();
	}
}
