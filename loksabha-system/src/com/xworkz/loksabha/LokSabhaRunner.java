package com.xworkz.loksabha;

public class LokSabhaRunner {


        public static void main(String[] args) {
            System.out.println("main started");

            LokSabha lokSabha = new LokSabha();

            lokSabha.setLokSabhaId(1);
            lokSabha.setPartyName("janatha party");
            LokSabha lokSabha1 = new LokSabha();

            lokSabha1.setLokSabhaId(2);
            lokSabha1.setMemberName("pradeepishwar");
            LokSabha lokSabha2 = new LokSabha();

            lokSabha2.setLokSabhaId(3);
            lokSabha2.setPartyName("prajakiya");
            lokSabha2.setMemberName("uppendhra");




            Politician politician = new Politician();
            politician.addLokSabha(lokSabha);
            politician.addLokSabha(lokSabha1);
            politician.addLokSabha(lokSabha2);

            politician.getAllLokSabha();

            System.out.println("Politician id:"+lokSabha.getLokSabhaId());
            System.out.println("Politician name:"+lokSabha.getMemberName());
            System.out.println("Politician id:"+lokSabha1.getPartyName());
            System.out.println("Politician name:"+lokSabha1.getLokSabhaId());


        }
    }










