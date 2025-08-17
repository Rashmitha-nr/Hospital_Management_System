package com.SpringHms.HMS.Controller;

import com.SpringHms.HMS.Entity.Appointment;
import com.SpringHms.HMS.Service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("demo2/App")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;
    @GetMapping("/fetch2")
    public ResponseEntity<List<Appointment>> getalldetails(){
        return ResponseEntity.ok(appointmentService.getalldetails());
    }
    @PostMapping
    public ResponseEntity<Appointment> insert(@RequestBody Appointment Ap){
        return ResponseEntity.ok(appointmentService.insert(Ap));

    }
    @PutMapping("{id}")
    public ResponseEntity<Appointment> update(@PathVariable Long id,@RequestBody Appointment A){
        return ResponseEntity.ok(appointmentService.update(id,A));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Appointment> delete(@PathVariable Long id){
        return ResponseEntity.ok(appointmentService.delete(id));
    }
}
