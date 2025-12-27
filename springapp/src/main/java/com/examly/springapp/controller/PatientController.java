package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Patient;
import com.examly.springapp.service.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @PostMapping
    public ResponseEntity<Patient>addPatient(@RequestBody Patient patient)
    {
        Patient savedPatient=patientService.addPatient(patient);
        return new ResponseEntity<>(savedPatient,HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Patient>getPatientById(@PathVariable Long id)
    {
        Patient patient=patientService.getPatientById(id);
        return new ResponseEntity<>(patient,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient>updatePatient(@PathVariable Long id,@RequestBody Patient patient)
    {
        Patient  updatedPatient=patientService.updatePatient(id,patient);
         return new ResponseEntity<>(updatedPatient,HttpStatus.OK);
    }

    
}
