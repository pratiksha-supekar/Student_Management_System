package com.repository;

import java.io.Serializable;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.app.entity.Student;

@Repository
public class StudentCRUDRepository {

	@Autowired
	private SessionFactory sessionFactory;
	
	public Serializable createStudent( Student student) {
		Session session = null;
		Transaction transaction = null;
		Serializable obj = null;
		try {
			session = sessionFactory.openSession();
			transaction = session.beginTransaction();
			obj = session.save(student);
			transaction.commit();
			
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
		}
		return obj;
	}
	
	
	public List<Student> getAllStudent(){
		Session session = null;
		List<Student> list = null;
		
		try {
			session = sessionFactory.openSession();
			Criteria criteria = session.createCriteria(Student.class);
			list = criteria.list();
			
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
		}
		return list;
	}
	
	//student parameter, client update data
	
	public void updateStudent(int id,Student student) {
		Session session = null;
		Transaction transaction = null;
		
		try {
			session = sessionFactory.openSession();
			transaction = session.beginTransaction();
			
			//database student object
			
			Student s = session.get(Student.class, id);
			
			//student.getName():: updated data from sending client
			//s.setName:: we are setting/updating the data of database object
			
			s.setName(student.getName());
			s.setMarks(student.getMarks());
			s.setRollNum(student.getRollNum());
			
			session.update(s);
			transaction.commit();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
		}
	}
	
	public void deleteStudent(int id) {
		Session session = null;
		Transaction transaction = null;
		
		try {
			session = sessionFactory.openSession();
			transaction = session.beginTransaction();
			
			//database student object
			Student s = session.get(Student.class, id);
			
			session.delete(s);
			
			transaction.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
		}
	}
}
	
	

