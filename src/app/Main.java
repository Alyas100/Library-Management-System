package app;

import data.DatabaseHelper;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
     public class Main {
         public static void main(String[] args) {

             DatabaseHelper.initializeDatabase();  // Create DB + table if missing
             System.out.println("App started.");

             // try to inset dummy book
            DatabaseHelper.insertBook("harry potter", "stephen", "abc123");


         }


     }







