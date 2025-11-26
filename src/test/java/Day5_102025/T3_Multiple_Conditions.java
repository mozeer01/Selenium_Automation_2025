package Day5_102025;

public class T3_Multiple_Conditions {
    public static void main(String[] args) {
        //declare the integer variables
        int a = 25;
        int b = 20;
        int c = 30;

        //using multiple condition verify when a+b is greater than c, less than c or equal to c
        if (a + b > c) {
            System.out.println("The value of a + b is greater than c");
        } else if (a + b < c) {
            System.out.println("The value of a + b is less than c");
        } else {
            System.out.println("The value of a + b is equal to c");
        }
    }//end of main
}//end of class