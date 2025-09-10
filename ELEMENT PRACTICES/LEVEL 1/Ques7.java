/*Write a Program to compute the volume of Earth in km^3 and miles^3
Hint => Volume of a Sphere is (4/3) * pi * r^3 and radius of earth is 6378 km
O/P => The volume of earth in cubic kilometers is ____ and cubic miles is ____
*/
import java.util.*;
public class Ques7{
    public static void main(String[] args){
         double rKm = 6378;
        double volumeKm = (4.0 / 3.0) * 3.14159 * rKm * rKm * rKm;
        double rMiles = rKm * 0.621371;
        double cubicMiles = (4.0 / 3.0) * 3.14159 * rMiles * rMiles * rMiles;
        System.out.println("The volume of earth in cubic kilometers is " + volumeKm+" cubic miles is "+cubicMiles);
        
    }
}

/* USING SIMPLE MATH FUNCTIONS OF JAVA
        double radiusKm = 6378;
        double volumeKm = (4.0 / 3.0) * Math.PI * Math.pow(radiusKm, 3);
        double radiusMiles = radiusKm * 0.621371;
        double volumeMiles = (4.0 / 3.0) * Math.PI * Math.pow(radiusMiles, 3);
        System.out.println("The volume of earth in cubic kilometers is " + volumeKm);
        System.out.println("The volume of earth in cubic miles is " + volumeMiles);
 */