package com.xworkz.library;

public class LibraryRunner {

        public static void main(String[] args) {
            System.out.println("main started");

            Library library = new Library();

            library.setLibraryId(1);
            library.setLibraryName("central library");
            Library  library1= new Library();

            library1.setLibraryId(2);
            library1.setLibraryName("college library");
            Library library2 = new Library();

            library2.setLibraryId(3);
            library2.setLibraryName("university library");

            Book book = new Book();
            book.addBooks(book);
            book.addBooks(book);
            book.addBooks(book);


            System.out.println("Library id:"+library.getLibraryId());
            System.out.println("Library name:"+library.getLibraryName());
            System.out.println("Library id:"+library1.getLibraryId());
            System.out.println("Library name:"+library1.getLibraryName());
            System.out.println("Library id:"+library2.getLibraryId());
            System.out.println("Library name:"+library2.getLibraryName());

        }
    }


