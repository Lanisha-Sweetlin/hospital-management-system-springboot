package com.examly.springapp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;

@Service
public class MedicalRecordService {
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    public MedicalRecord addMedicalRecord(MedicalRecord medicalRecord)
    {
        return medicalRecordRepository.save(medicalRecord);
    }
    public List<MedicalRecord>getAllMedicalRecords()
    {
        return medicalRecordRepository.findAll();
    }
    public MedicalRecord getMedicalRecordById(Long id)
    {
        return medicalRecordRepository.findById(id).orElse(null);
    }
    public List<MedicalRecord>getMedicalRecordsByPatientId(Long patientId)
    {
        return medicalRecordRepository.findByPatientId(patientId);
    }

    public MedicalRecord updateMedicalRecord(Long id,MedicalRecord record)
    {
        MedicalRecord existing=medicalRecordRepository.findById(id).orElse(null);
        if(existing != null)
        {
            record.setId(id);
            return medicalRecordRepository.save(record);
        }
        return null;
         
    }

    public boolean deleteMedicalRecord(Long id)
    {
        if(medicalRecordRepository.existsById(id))
        {
            medicalRecordRepository.deleteById(id);
            return true;

        }
        return false;
    }
   

    
}
