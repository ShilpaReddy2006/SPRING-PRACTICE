package sample;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			System.out.println("shilpa");
	}

}
package com.sms.student_management_system.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Student{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String name;
	private String course;
	private double fee;
	public Student() {
		
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id=id;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
		
	}
	public String getCourse(String course) {
		return course;
	}
	public void setCourse(String course) {
		this.course=course;
		
	}
	public double getFee(double fee) {
		return fee;
	}
	public void setFee(double fee) {
		this.fee=fee;
		
	}
	
	
	
}