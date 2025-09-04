package com.xworkz.hospital;

public class HospitalRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        Patient patient = new Patient();
        patient.setPatientId(1);
        patient.setPatientName("raki");
        patient.setAge(22);

        Patient patient1 = new Patient();
        patient1.setPatientId(2);
        patient1.setPatientName("sitha");
        patient1.setAge(55);

        Patient patient2 = new Patient();
        patient2.setPatientId(3);
        patient2.setPatientName("dhanu");
        patient2.setAge(11);

        Patient patient3 = new Patient();
        patient3.setPatientId(4);
        patient3.setPatientName("baba");
        patient3.setAge(88);

        Patient patient4 = new Patient();
        patient4.setPatientId(5);
        patient4.setPatientName("babi");
        patient4.setAge(200);


        Hospital hospital = new Hospital();
        hospital.addPatient(patient);
        hospital.addPatient(patient1);
        hospital.addPatient(patient2);
        hospital.addPatient(patient3);
        hospital.addPatient(patient4);





        hospital.updatePatientAgeById(100 ,1);
        hospital.updatePatientAgeById(24,2);
        hospital.updatePatientAgeById(55,3);
        hospital.updatePatientAgeById(11,4);

        hospital.getAllPatients();


    }
}
