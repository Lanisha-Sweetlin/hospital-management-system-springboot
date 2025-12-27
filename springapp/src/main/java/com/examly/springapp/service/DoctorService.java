package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;


@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor addDoctor(Doctor doctor)
    {
        return doctorRepository.save(doctor);
    }
    public List<Doctor>getAllDoctors()
    {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(int id)
    {
       return doctorRepository.findById((long)id).orElse(null);
    }

    public Doctor updateDoctor(int id,Doctor doctor)
    {
        if(! doctorRepository.existsById((long)id))
        {
            return null;
        }
        doctor.setId((long)id);
        return doctorRepository.save(doctor);
    }
   public boolean deleteDoctor(int id) {
    if (!doctorRepository.existsById((long) id)) {
        return false;
    }
    doctorRepository.deleteById((long) id);
    return true;
}

public Page<Doctor>getDoctorsByPage(Pageable pageable)
{
    return doctorRepository.findAll(pageable);
}
    


}
