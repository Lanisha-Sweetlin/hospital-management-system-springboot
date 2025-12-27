package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.GenerationType;

@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientId;

    @Column
    private String name;

    @Column
    private String email;

    @Column
    private String phone;

    @Column
    private String address;

    @Column
    private int age;

    public Patient() {}

    public Long getId()
    {
        return patientId;
    }
    public void setId(Long patientId)
    {
        this.patientId=patientId;
    }

    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
         this.name=name;
    }
    
    public String getEmail()
    {
        return email;
    }
    public void setEmail(String email)
    {
         this.email=email;
    }

    public String getPhone()
    {
        return phone;
    }
    public void setPhone(String phone)
    {
         this.phone=phone;
    }

    public String getAdd()
    {
        return address;
    }
    public void setAdd(String address)
    {
         this.address=address;
    }
    
    public int getAge()
    {
        return age;
    }
    public void setAge(int age)
    {
        this.age=age;
    }






    
}
