package com.sks.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Entity
@Table(name = "Student_Jpa_Tab")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
	@Id
	@SequenceGenerator(name = "gen1",allocationSize = 1,initialValue = 1)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.AUTO)
	private Long rollNo;
	
	@NonNull
	@Column(length = 30)
	private String sname;
	
	@NonNull
	@Column(length = 30)
	private String sdept;
	
	@NonNull
	@Column(length = 30)
	private String sem;
	
	@NonNull
	@Column(length = 30)
	private String gpa;
	
	@NonNull
	@Column(length = 30)
	private String email;
	

}
