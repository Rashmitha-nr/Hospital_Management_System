package com.SpringHms.HMS;

import com.SpringHms.HMS.Entity.Appointment;
import com.SpringHms.HMS.Entity.Doctor;
import com.SpringHms.HMS.Entity.Patient;
import com.SpringHms.HMS.Repository.AppointmentRepository;
import com.SpringHms.HMS.Repository.DoctorRepository;
import com.SpringHms.HMS.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HmsApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(HmsApplication.class, args);
	}
	@Autowired
	private DoctorRepository doctorRepository;
	@Autowired
	private PatientRepository patientRepository;
	@Autowired
	private AppointmentRepository appointmentRepository;


	@Override
	public void run(String... args) throws Exception {
		Doctor d=new Doctor();
		d.setId(1L);
		d.setName("Harshitha");
		d.setSpecialization("physiotherapist");
		d=doctorRepository.save(d);

		Patient p=new Patient();
		p.setId(1L);
		p.setName("manjula");
		p.setAge(36);
		p=patientRepository.save(p);

		Appointment A=new Appointment();
		A.setId(1L);
		A.setDoctor(d);
		A.setPatient(p);
		A.setDate("12-8-2025");
		A=appointmentRepository.save(A);

	}
}


