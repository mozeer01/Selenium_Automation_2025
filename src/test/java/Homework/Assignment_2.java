package Homework;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Assignment_2 {
    public static void main(String[] args) {

        //Arraylist String
        ArrayList <String> region = new ArrayList<>();
        region.add("NewYork");
        region.add("LosAngeles");
        region.add("Dallas");

        //Arraylist Int
        ArrayList <Integer> areaCode = new ArrayList<>();
        areaCode.add(212);
        areaCode.add(213);
        areaCode.add(214);

        System.out.println("\tThe first value of the region list is " + region.get(0) + " The last value is " + region.get(2));
        System.out.println("\tThe second value of the area code list is " + areaCode.get(1) + " The third value is " + areaCode.get(2));
        System.out.println("\tThe size of the region list is " + region.toArray().length);


    }//end of main
}//end of class
