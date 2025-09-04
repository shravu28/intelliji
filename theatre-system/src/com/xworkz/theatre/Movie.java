package com.xworkz.theatre;

public class Movie {

        Theatre[] theatres = new Theatre[3];
        int index;

        public boolean addTheatre(Theatre theatre){
            boolean isTheatreAdded = false;
            if (theatre !=null){
                theatres[index++]=theatre;
                isTheatreAdded = true;

            }
            else{
                System.out.println("Invalid Theatre");
            }
            return isTheatreAdded;

        }
        public void getAllTheatre(){
            System.out.println("List of theatre are:");
            for(Theatre theatre:theatres)
                System.out.println("The theatre is:"+theatre.getTheatreId());
        }
    }




