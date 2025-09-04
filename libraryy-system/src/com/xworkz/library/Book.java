package com.xworkz.library;

public class Book {

        Book[] books = new Book[3];
        int index;

        public boolean addBooks(Book book){
            boolean isBookAdded = false;
            if (book !=null){
                books[index++]=book;
                isBookAdded = true;

            }
            else{
                System.out.println("Invalid Book");
            }
            return isBookAdded;

        }
        public void getAllBook(){
            System.out.println("List of product are:");
            for(Book product:books){

            }

        }
    }


