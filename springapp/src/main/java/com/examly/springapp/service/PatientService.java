package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;

@Service
public class PatientService {
    
    @Autowired
    private PatientRepository patientRepository;

    public Patient addPatient(Patient patient)
    {
        return patientRepository.save(patient);
    }

    public Patient getPatientById(Long id)
    {
        return patientRepository.findById(id).orElse(null);
    }

    public Patient updatePatient(Long id,Patient patient)
    {
        patient.setId(id);
        return patientRepository.save(patient);
    }

}
