/*
final double PI = 3.14159;
 final makes the variable constant.
 The value of PI cannot be changed later.
 PI is written in uppercase because it is a constant.
double radius = 7;
This stores the radius of the circle.
double area = PI * radius * radius;
The formula used is:Area of circle = π × radius × radius
Output Area of circle = 153.93791 
*/







public class ConstantsDemo {
    public static void main (String [] args) {

        //CONSTANT VALUES
        final double PI = 3.14159;
        final int DAYS_IN_WEEK = 7;

        //REGULAR VARIABLE
        int radius = 5;
        
        //CALCULATE CIRCLE AREA
        double area = PI * radius * radius ;

        System.out.println ("Value of PI: "  + PI);
        System.out.println ("Days in a week: " + DAYS_IN_WEEK);
        System.out.println ("Radius: " + radius);
        System.out.println ("Area of circle: " + area);

        //A REGULAR VARIABLE CAN BE CHANGED 
        radius = 10;

        double newArea = PI * radius * radius;
        System.out.println ("Updated radius: "  + radius);
        System.out.println ("New area: "  + newArea);



    }

    
}
