package com.xworkz.loksabha;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LokSabha {

    private  int  LokSabhaId;
    private String memberName;
    private String partyName;
    private String stateName;
    private int termNumber;
    private  String primeMinisterName;

}
