package com.xworkz.institute;

public class Institute {


        Trainee[] trainees = new Trainee[3];
        int index;

        public boolean addTrainee(Trainee trainee){
            boolean isTraineeAdded = false;
            if (trainee !=null){
                trainees[index++]=trainee;
                isTraineeAdded = true;

            }
            else{
                System.out.println("Invalid Trainee");
            }
            return isTraineeAdded;

        }
        public void getAllTrainee(){
            System.out.println("List of trainee are:");
            for(Trainee trainee:trainees)
                System.out.println("The trainee is:"+trainee.getTraineeId());
        }
    }


