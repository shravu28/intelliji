package com.xworkz.theatre;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Theatre {


    private  int  theatreId;
    private String theatreName;
    private String address;
    private String openingTime;
    private int totalMembers;
    private  String ClosingTime;



}
