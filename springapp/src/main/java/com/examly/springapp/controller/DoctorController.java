package com.examly.springapp.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;


@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@RequestBody(required = false) Doctor doctor)

    {
        if(doctor==null)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Doctor savedDoctor=doctorService.addDoctor(doctor);
        return new ResponseEntity<>(savedDoctor,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Doctor>>getAllDoctors()
    {
        List<Doctor>doctors=doctorService.getAllDoctors();
        if(doctors.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(doctors,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor>getDoctorById(@PathVariable int id)
    {
        Doctor doctor=doctorService.getDoctorById(id);
        if(doctor==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(doctor,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor>updateDoctor(@PathVariable int id,@RequestBody Doctor doctor)
    {
        Doctor updatedDoctor=doctorService.updateDoctor(id, doctor);
        if(updatedDoctor==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updatedDoctor,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteDoctor(@PathVariable int id)
    {
        if(! doctorService.deleteDoctor(id))
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Doctor>>getDoctorsByPage(@PathVariable int page,@PathVariable int size)
    {
        Pageable pageable=PageRequest.of(page,size);
        Page<Doctor>doctorPage=doctorService.getDoctorsByPage(pageable);
        return new ResponseEntity<>(doctorPage,HttpStatus.OK);
    }
}