package com.xworkz.institute;

public class InstituteRunner {


        public static void main(String[] args) {
            System.out.println("main started");

            Trainee trainee = new Trainee();

            trainee.setTraineeId(1);
            trainee.setTraineeName("dev");
            Trainee trainee1 = new Trainee();

            trainee1.setTraineeId(2);
            trainee1.setTraineeName("amith");
            Trainee trainee2 = new Trainee();

            trainee2.setTraineeId(3);
            trainee2.setTraineeName("Akshara");

            Institute institute = new Institute();
            institute.addTrainee(trainee);
            institute.addTrainee(trainee1);
            institute.addTrainee(trainee2);
            institute.getAllTrainee();

            System.out.println("Trainee id:"+trainee.getTraineeId());
            System.out.println("Trainee name:"+trainee.getTraineeName());
            System.out.println("Trainee id:"+trainee1.getTraineeId());
            System.out.println("Trainee name:"+trainee1.getTraineeName());
            System.out.println("Trainee id:"+trainee2.getTraineeId());
            System.out.println("Trainee name:"+trainee2.getTraineeName());

        }
    }


