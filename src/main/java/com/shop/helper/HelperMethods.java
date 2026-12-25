package main.java.com.shop.helper;

import java.util.Scanner;

public class HelperMethods {

    static Scanner in = new Scanner(System.in);


    public static int readInt(Scanner in){
        while(true){
            try{
                return Integer.parseInt(in.nextLine());
            }
            catch(NumberFormatException e){
                System.out.print("Must be a number, try again: ");
            }
        }
    }

    public static double readDouble(Scanner in){
        while(true){
            try{
                return Double.parseDouble(in.nextLine());
            }
            catch(NumberFormatException e){
                System.out.print("Must be a number, try again: ");
            }
        }
    }
//
    public static String readNonBlank(Scanner in){
        while(true){
            String input = in.nextLine();
            if(!input.isBlank()){
              return input;
            }
            System.out.print("Must not be blank, try again: ");
        }
    }

    public static String readNonBlankThrows(Scanner in){
        String input = in.nextLine();
        if(!input.isBlank()){
            return input;
        }
        throw new IllegalArgumentException("Invalid value.");
    }

    public static int readIntThrows(Scanner in){
        try {
            return Integer.parseInt(in.nextLine());
        }catch(NumberFormatException e){
        throw new IllegalArgumentException("Invalid value, must be a number");
        }
    }

    public static double readDoubleThrows(Scanner in){
        try {
            return Double.parseDouble(in.nextLine());
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("Invalid value, must be a number");
        }
    }


    public static boolean isIntPositive(int num){
        return num>0;
    }
    public static boolean isDoublePositive(double num){
        return num>0;
    }

//    public static boolean isNumBlank(int num){
//        while(true){
//            if()
//        }
//    }





}
