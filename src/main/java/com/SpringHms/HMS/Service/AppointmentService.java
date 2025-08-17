package com.SpringHms.HMS.Service;

import com.SpringHms.HMS.Entity.Appointment;
import com.SpringHms.HMS.Repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    public List<Appointment> getalldetails() {
        return appointmentRepository.findAll();
    }

    public Appointment insert(Appointment Ap) {
        return appointmentRepository.save(Ap);
    }

    public Appointment update(Long id, Appointment A) {
        Appointment appointment=appointmentRepository.findById(id).orElse(null);
        appointment.setDoctor(A.getDoctor());
        appointment.setPatient(A.getPatient());
        appointment.setDate(A.getDate());
        return appointmentRepository.save(appointment);
    }

    public Appointment delete(Long id) {
        Appointment appointment1=appointmentRepository.findById(id).orElse(null);
        if(appointment1!=null){
            appointmentRepository.delete(appointment1);
        }
        return appointment1;

    }
}
