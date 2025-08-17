package com.SpringHms.HMS.Controller;

import com.SpringHms.HMS.Entity.Patient;
import com.SpringHms.HMS.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("demo1/Patient")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @GetMapping("/fetch1")
    public ResponseEntity<List<Patient>> getalldetails(){
        return ResponseEntity.ok(patientService.getalldetails());
    }
    @PostMapping
    public ResponseEntity<Patient> insertpatient(@RequestBody Patient p){
        return ResponseEntity.ok(patientService.insertpatient(p));
    }
    @PutMapping("{id}")
    public ResponseEntity<Patient> update(@PathVariable Long id,@RequestBody Patient p1){
        return ResponseEntity.ok(patientService.update(id,p1));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Patient> delete(@PathVariable Long id){
        return ResponseEntity.ok(patientService.delete(id));
    }
}
