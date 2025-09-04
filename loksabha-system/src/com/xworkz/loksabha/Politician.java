package com.xworkz.loksabha;

public class Politician {



        LokSabha[] lokSabhas = new LokSabha[3];
        int index;

        public boolean addLokSabha(LokSabha lokSabha){
            boolean isLokSabhaAdded = false;
            if (lokSabha !=null){
                lokSabhas[index++]=lokSabha;
                isLokSabhaAdded = true;

            }
            else{
                System.out.println("Invalid LokSabha");
            }
            return isLokSabhaAdded;

        }
        public void getAllLokSabha(){
            System.out.println("List of loksabha are:");
            for(LokSabha lokSabha:lokSabhas)
                System.out.println("The loksabha is:"+lokSabha.getLokSabhaId());
        }
    }






