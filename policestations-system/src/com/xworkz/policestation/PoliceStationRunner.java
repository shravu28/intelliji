package com.xworkz.policestation;

public class PoliceStationRunner {



        public static void main(String[] args) {
            System.out.println("main started");

            Police police = new Police();

            police.setPoliceId(1);
            police.setPoliceName("raj");
            Police police1 = new Police();

            police1.setPoliceId(2);
            police1.setPoliceName("vikram");
            Police police2 = new Police();

            police2.setPoliceId(3);
            police2.setPoliceName("arjun");
            police2.setAddress("bengaluru");
            Police police3 = new Police();

            police3.setPoliceId(4);
            police3.setPoliceName("karna");
            police3.setPoliceStationName("central police");
            police3.setGender("male");
            Police police4 = new Police();

            police4.setPoliceId(5);
            police4.setPoliceName("kiranraj");
            police4.setAddress("rajajinagar");
            Police police5 = new Police();

            police5.setPoliceId(6);
            police5.setPoliceName("sharma");
            police5.setAddress("hassan");

            PoliceStation policeStation = new PoliceStation();
            policeStation.addPolice(police);
            policeStation.addPolice(police1);
            policeStation.addPolice(police2);
            policeStation.addPolice(police3);
            policeStation.addPolice(police4);
            policeStation.addPolice(police5);

            policeStation.getAllPolices();

            System.out.println("Police id:"+police.getPoliceId());
            System.out.println("Police name:"+police.getPoliceName());
            System.out.println("Police id:"+police1.getPoliceId());
            System.out.println("Police name:"+police1.getPoliceName());
            System.out.println("Police id:"+police2.getPoliceId());
            System.out.println("Police name:"+police2.getPoliceName());
            System.out.println("Police name:"+police3.getPoliceName());
            System.out.println("Police name:"+police3.getPoliceName());
            System.out.println("Police name:"+police4.getPoliceName());
            System.out.println("Police name:"+police4.getPoliceName());
            System.out.println("Police name:"+police5.getPoliceName());
            System.out.println("Police name:"+police5.getPoliceName());

        }
    }


