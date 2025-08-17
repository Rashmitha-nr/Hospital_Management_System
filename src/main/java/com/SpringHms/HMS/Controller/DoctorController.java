package com.SpringHms.HMS.Controller;

import com.SpringHms.HMS.Entity.Doctor;
import com.SpringHms.HMS.Service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("demo/doctor")

public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping("/fetch")
    public ResponseEntity<List<Doctor>> getalldetails(){
        return ResponseEntity.ok(doctorService.getalldetails());
    }
    @PostMapping("/insert")
    public ResponseEntity<Doctor> insertdoctor(@RequestBody Doctor Doc){
        return ResponseEntity.ok(doctorService.insertdoctor(Doc));
    }
    @PutMapping("{id}")
    public ResponseEntity<Doctor> update(@PathVariable Long id,@RequestBody Doctor doc1){
        return ResponseEntity.ok(doctorService.update(id,doc1));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Doctor> deletedoctor(@PathVariable Long id){
        return ResponseEntity.ok(doctorService.deletedoctor(id));
    }
}
