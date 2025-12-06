package com.ty;

import java.util.Arrays;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class saveData {
     public static void main(String[] args) {

         EntityManagerFactory  entityManagerFactory =Persistence.createEntityManagerFactory("vikas");
            EntityManager  entityManager =entityManagerFactory.createEntityManager();
            EntityTransaction entityTransaction=entityManager.getTransaction();
            Student s1 = new Student();
            s1.setName("Anushka");

            Student s2 = new Student();
            s2.setName("ashni");
              
           
              

            Course c1 = new Course();
            c1.setCourseName("Java");

            Course c2 = new Course();
            c2.setCourseName("SQL");
            
            
            
            s1.setCourses(Arrays.asList(c1, c2));
            s2.setCourses(Arrays.asList(c1));

            

            entityTransaction.begin();
            entityManager.persist(c1);
            entityManager.persist(c2);
            entityManager.persist(s1);
            entityManager.persist(s2);
            entityTransaction.commit();

            System.out.println("Data Inserted Successfully!");
            


}
}