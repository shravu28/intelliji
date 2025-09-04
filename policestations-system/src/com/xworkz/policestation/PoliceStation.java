package com.xworkz.policestation;

public class PoliceStation {


        Police[] polices = new Police[6];
        int index;

        public boolean addPolice(Police police){
            boolean isPoliceAdded = false;
            if (police !=null){
                polices[index++]=police;
                isPoliceAdded = true;

            }
            else{
                System.out.println("Invalid Police");
            }
            return isPoliceAdded;

        }
        public void getAllPolices(){
            System.out.println("List of police are:");
            for(Police police:polices)
                System.out.println("The police is:"+police.getPoliceId());
        }
    }


