package com.xworkz.hospital;

public class Hospital {
    Patient[] patients = new Patient[5];
    int index;

    public boolean addPatient(Patient patient) {
        boolean isPatientAdded = false;
        if (patient != null) {
            patients[index++] = patient;
            isPatientAdded = true;
        } else {
            System.out.println("Invalid patient");
        }
        return isPatientAdded;
    }

    public boolean updatePatientAgeById(int updatedAge, int existingId) {
        System.out.println("invoked updatePatientAgeById");
        boolean ageupdated = false;
        for (Patient patient : this.patients) {
            if (patient.getPatientId() == existingId) {
                patient.setAge(updatedAge);
                System.out.println("Age is updated");
                ageupdated = true;
            }

        }

        if (ageupdated == false) System.out.println("Patient Id" + existingId + "does not exit");
        return ageupdated;
    }




        public void getAllPatients () {
            System.out.println("List of patient are:");
            for (Patient patient : patients) {

                System.out.println("Patient id:" + patient.getPatientId());
                System.out.println("Patient name:" + patient.getPatientName());
                System.out.println("Patient age:" + patient.getAge());
                System.out.println("Patient id:" + patient.getPatientId());
                System.out.println("Patient name:" + patient.getPatientName());
                System.out.println("Patient age:" + patient.getAge());
                System.out.println("Patient id:" + patient.getPatientId());
                System.out.println("Patient name:" + patient.getPatientName());
                System.out.println("Patient age:" + patient.getAge());
                System.out.println("-------------------------------------");



            }
        }

    }