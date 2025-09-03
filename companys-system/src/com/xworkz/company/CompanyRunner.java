package com.xworkz.company;

public class CompanyRunner {


        public static void main(String[] args) {
            System.out.println("main started");

            Patient patient = new Patient();

            patient.setPatientId(1);
            patient.setPatientName("Dhanya");
            Patient patient1 = new Patient();

            patient1.setPatientId(2);
            patient1.setPatientName("dithi");
            Patient patient2 = new Patient();

            patient2.setPatientId(3);
            patient2.setPatientName("deeksha");

            Hospital hospital = new Hospital();
            hospital.addPatient(patient);
            hospital.addPatient(patient1);
            hospital.addPatient(patient2);
            hospital.getAllPatients();

            System.out.println("Patient id:"+patient.getPatientId());
            System.out.println("Patient name:"+patient.getDiseaseName());
            System.out.println("Patient id:"+patient1.getPatientId());
            System.out.println("Patient name:"+patient1.getPatientName());
            System.out.println("Patient id:"+patient2.getPatientId());
            System.out.println("Patient name:"+patient2.getDiseaseName());

        }
    }



