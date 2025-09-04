package com.xworkz.library;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Library {



        private  int  libraryId;
        private String libraryName;
        private String address ;
        private String openingTime;
        private int totalBooks;
        private  String closingTime;
    }


