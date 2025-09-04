package com.xworkz.theatre;

public class TheatreRunner {

        public static void main(String[] args) {
            System.out.println("main started");

            Theatre theatre = new Theatre();

            theatre.setTheatreId(1);
            theatre.setTheatreName("Navaranga");
            Theatre theatre1 = new Theatre();

            theatre1.setTheatreId(2);
            theatre1.setTheatreName("govardhan");
            Theatre theatre2 = new Theatre();

            theatre2.setTheatreId(3);
            theatre2.setTheatreName("HPC");
            theatre2.setAddress("shivamogga");



            Movie movie = new Movie();
            movie.addTheatre(theatre);
            movie.addTheatre(theatre1);
            movie.addTheatre(theatre2);


            movie.getAllTheatre();

            System.out.println("Theatre id:"+theatre.getTheatreId());
            System.out.println("Theatre name:"+theatre1.getTheatreName());
            System.out.println("Theatre id:"+theatre1.getTheatreId());
            System.out.println("Theatre name:"+theatre2.getTheatreName());


        }
    }












