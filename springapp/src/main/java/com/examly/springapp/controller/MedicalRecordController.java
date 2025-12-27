package com.examly.springapp.controller;

import java.util.List;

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
import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.service.MedicalRecordService;

@RestController
@RequestMapping("/medicalrecords")

public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping
    public ResponseEntity<MedicalRecord>addMedicalRecord(@RequestBody MedicalRecord medicalRecord)
    {
        MedicalRecord saved=medicalRecordService.addMedicalRecord(medicalRecord);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecord>getMedicalRecordById(@PathVariable Long id)
    {
        MedicalRecord record=medicalRecordService.getMedicalRecordById(id);
        return new ResponseEntity<>(record,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecord>updateMedicalRecord(@PathVariable Long id,@RequestBody MedicalRecord medicalRecord)
    {
        MedicalRecord updated=medicalRecordService.updateMedicalRecord(id,medicalRecord);
        return new ResponseEntity<>(updated,HttpStatus.OK);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?>getMedicalRecordsByPatientId(@PathVariable Long patientId)
 {
       List<MedicalRecord>records=medicalRecordService.getMedicalRecordsByPatientId(patientId);
       if(records.isEmpty())
       {
        return new ResponseEntity<>("No medical records found",HttpStatus.NO_CONTENT);
       }
       return ResponseEntity.ok(records);
 }




}
