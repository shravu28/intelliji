package com.xworkz.hospital;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Patient {


    private  int  patientId;
    private String patientName;
    private String address;
    private String gender;
    private int age;
    private  String diseaseName;
}
