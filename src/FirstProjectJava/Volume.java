package FirstProjectJava;

import javax.imageio.ImageTranscoder;
import java.math.BigInteger;
import java.util.Scanner;

public class Volume {
//    public static void main(String[] args) {
//        float r,volume;
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter radius: ");
//        r = sc.nextFloat();                         // volume of sphere = (4/3) *3.14 *r *r *r
// //        volume =(float) 4/3*3.14f*r*r*r;
//        volume = (4.0f / 3.0f) * 3.14f * r*r*r;
//        System.out.println(volume);
//        System.out.printf("Volume =%.2f",volume);
//    }


//    public static void main(String[] args) {
//        Scanner s = new Scanner(System.in);
//
//        System.out.println("How many spheres? ");
//        int n = s.nextInt();
//
//        for (int i = 1; i <= n; i++) {
//            System.out.println("Enter radius of sphere " +i+ ": ");
//            float r = s.nextFloat();
//
//            float volume = (4.0f / 3.0f) *3.14f *r *r *r;
//            System.out.printf("Volume of sphere %d= %.2f\n",i,volume);
//        }
//   }


//      --------------------------------------------
//    public static void main(String[] args) {
//
//        Scanner s = new Scanner(System.in);
//        System.out.println("Enter radius: ");
//        float r = s.nextFloat();                      // volume of cone = 1/3 *3.14 *r *r *h
//
//        System.out.println("Enter height: ");
//        float h = s.nextFloat();
//
//        float volume = (1.0f/3.0f) *3.14f *r *r *h;
//        System.out.printf("volume of cone= %.2f ", +volume);
//    }


//      --------------------------------------

//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter radius: ");
//        float r = sc.nextFloat();                            // volume of cube
//
//        float volume = r*r*r;
//        System.out.println("volume of cube: "+volume);
//    }


//      ------------------------------------


//    public static void main(String[] args) {
//        Scanner s = new Scanner(System.in);
//        System.out.println("Enter base: ");
//        int b = s.nextInt();
//        System.out.println("Enter height: ");               // area of triangle
//        int h = s.nextInt();
//
//        int area = (b * h) /2;
//        System.out.println("Area of triangle: "+area);
//    }


//      ------------------------------------


//    public static void main(String[] args) {
//        Scanner s = new Scanner(System.in);
//        System.out.println("Convert celsius to fahrenheit...");
//        System.out.println("Enter celsius value: ");
//        float celsius = s.nextFloat();                  // celsius to fahrenheit
//        float conversion = celsius * (9.0f/5.0f) +32;
//        System.out.println("Fahrenheit conversion: "+conversion);
//    }


//      -----------------------------------


//    public static void main(String[] args) {
//        Scanner s = new Scanner(System.in);
//        System.out.println("Convert miles to kilometer...");
//        System.out.println("Enter miles: ");
//        float miles = s.nextFloat();                          // miles to kilometer
//
//        float mk = 1.609f *miles;
//        System.out.println("miles to kilometer: "+mk);
//    }


//    --------------------------------

//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Find simple interest.. ");
//
//        System.out.println("Enter principle: ");
//        double p = sc.nextDouble();
//        System.out.println("Enter rate: ");                 // simple interest
//        double r = sc.nextDouble();
//        System.out.println("Enter time: ");
//        double t = sc.nextDouble();
//
//        double si = p *r *t /100;
//        System.out.println("simple interest is: "+si);
//    }


//      -------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter radius: ");
//        float r = sc.nextFloat();
//
//        float area = 4 *3.14f *r *r;
//        System.out.println("Surface area of sphere: "+area);
//    }


//      ------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter radius: ");
//        float r = sc.nextFloat();
//        System.out.println("Enter height: ");
//        float h = sc.nextFloat();
//
//        float area = 2 * 3.14f *r *r + 2 *3.14f *r *h;
//        System.out.println("surface area of cylinder: "+area);
//    }


//      -------------------------------


//    public static void main(String[] args) {
//        Scanner s = new Scanner(System.in);
//        System.out.println("radius: ");
//        float radius = s.nextFloat();                     // circumference of circle
//
//        float circum = 2 *3.14f *radius;
//        System.out.println("circumference of circle: "+circum);
//    }


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter principal: ");
//        float p = sc.nextFloat();
//        System.out.println("Enter rate: ");
//        float r = sc.nextFloat();                   // C.I = P (1 + r/100) power(n) -P
//        System.out.println("Enter time: ");
//        float t = sc.nextFloat();
//
//        float ci = (float) (p * Math.pow((1 + r/100),t) -p);
//        System.out.println("C.I ="+ci);
//    }


//    --------------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter principal: ");
//        double p = sc.nextDouble();
//        System.out.println("Enter rate: ");
//        double r = sc.nextDouble();                   // C.I = P (1 + r/100) power(n) -P
//        System.out.println("Enter time: ");
//        double t = sc.nextDouble();
//
//        double ci = p * Math.pow((1 + r/100),t) -p;
//        System.out.println("C.I ="+ci);
//    }


//      ----------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter x1: ");
//        double x1 = sc.nextDouble();
//        System.out.println("Enter x2: ");
//        double x2 = sc.nextDouble();
//                                                    // distance between two points
//        System.out.println("Enter y1: ");
//        double y1 = sc.nextDouble();
//        System.out.println("Enter y2: ");
//        double y2 = sc.nextDouble();
//
//        double distance = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
// //        double distance = Math.sqrt(Math.pow(x2 - x1,2) + Math.pow(y2 - y1,2));
//
//        System.out.printf("Distance between two points = %.2f%n ",distance);
//        sc.close();
//    }


//      ----------------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);

//        System.out.println("Enter a: ");
//        double a = sc.nextDouble();
//        System.out.println("Enter b: ");
//        double b = sc.nextDouble();
//        System.out.println("Enter c: ");
//        double c = sc.nextDouble();
//
//        double root1 = (-b + Math.sqrt(b *b - 4 *a *c)) / (2 *a);
//        double root2 = (-b - Math.sqrt(b *b - 4 *a *c)) / (2 *a);
//        System.out.println("Root 1: "+root1);
//        System.out.println("Root 2: "+root2);
//        sc.close();
//    }


//      --------------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter weight(in kgs): ");
//        double w = sc.nextDouble();
                                                                // BMS - Body Mass Index
// //        System.out.println("Enter height(in meters): ");
// //        double h = sc.nextDouble();
//
//        System.out.println("Enter height(in feet): ");
//        double hFeet = sc.nextDouble();
//
//        double hMeters = hFeet * 0.304;  // convert height in feet to meters   ( 1 ft = 0.304 m )
//
//        double BMI = w / (hMeters *hMeters);
//        System.out.printf("BMI: %.2f%n",BMI);
//
// //        double BMI = w / (h *h);
// //        System.out.printf("BMI: %.2f",BMI);
//
//        if (BMI < 18) {
//            System.out.println("Underweight");
//        } else if (BMI < 25) {
//            System.out.println("Normal weight");
//        } else if (BMI < 30) {
//            System.out.println("Overweight");
//        } else {
//            System.out.println("Obese");
//        }
//

//      ------------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter degree: ");
//        double degree = sc.nextFloat();                      // degrees to radians
//
//        double radian = degree  * (Math.PI /180);
//        System.out.printf("%.0f degrees = %.2f radians",degree,radian);
//    }


//      -----------------------------------

//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter opposite: ");
//        double opposite = sc.nextDouble();                    // Angle of Elevation
//        System.out.println("Enter adjacent: ");
//        double adjacent = sc.nextDouble();              // Math methods use double by default
//
//        double angleRad = Math.atan(opposite /adjacent);     // calculate angle in radians
//        double angleDeg = Math.toDegrees(angleRad);          // convert radians to degrees
//
//        System.out.printf("Angle of elevation: %.2f degrees",angleDeg);
//    }


//      -----------------------------------


//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("value of k: ");
//        double k = sc.nextDouble();
//                                                                    // logarithmic growth
//        System.out.println("value of x: ");
//        double x = sc.nextDouble();
//
//        double logAr = k * Math.log(x);     // natural logarithmic growth
//        System.out.printf("logarithmic growth: %.2f",logAr);
//    }


//      -------------------------------------


//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter base: ");
//        double b = sc.nextDouble();
//                                                                    // power calculation
//        System.out.println("Enter exponent: ");
//        double e = sc.nextDouble();
//
//        double power = Math.pow(b, e);       // Math.pow(b, e) - computes b power e.
//        double sqRoot = Math.sqrt(b);
//        double cubeRoot = Math.cbrt(b);
//
//        System.out.printf("%.2f raised to the power %.2f = %.2f\n", b, e, power);
//        System.out.printf("Square root of %.2f = %.2f\n", b, sqRoot);
//        System.out.printf("Cube root of %.2f = %.2f ", b, cubeRoot);
//        sc.close();
//    }


//          ----------------------------------


//    public static void main(String[] args) {
//
//        Scanner sc= new Scanner(System.in);
//        System.out.println("n: ");
//        double n1 = sc.nextDouble();
//                                                      // Square Root and Cube Root
//        double square = Math.sqrt(n1);
//        double cubeRoot = Math.cbrt(n1);
//        System.out.printf("Square of %.2f = %.2f\n",n1,square);
//        System.out.printf("Cube root of %.2f = %.2f",n1,cubeRoot);
//    }


//      --------------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter side: ");
//        double side = sc.nextDouble();                      // Area of Equilateral triangle
//
//        double area = Math.sqrt(3)/4 * side *side;
//        System.out.printf("Area of eqTriangle is: %.2f ",area);
//    }


//      ---------------------------------


//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a: ");
//        double a = sc.nextDouble();
//                                                            // Absolute difference
//        System.out.println("Enter b: ");
//        double b = sc.nextDouble();
//
//        double d = Math.abs(a - b);
//        System.out.printf("Absolute difference:%.2f",d);
//        sc.close();
//    }


//      -----------------------------------


//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Exponent : ");
//        double expo = sc.nextDouble();
//        System.out.println("Base: ");
//        double base = sc.nextDouble();                          // exponential growth
//
// //        double d = Math.exp(expo * Math.log(base));
//        double d = Math.pow(base, expo);
//        System.out.printf("exponential growth: %.2f ",d);
//        sc.close();
//    }


//      ---------------------------------


//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a: ");
//        double x = sc.nextDouble();
//        System.out.println("Enter b: ");
//        double y = sc.nextDouble();
//                                                            // ceiling and floor
//        double ceilValue = Math.ceil(x);
//        double floorValue = Math.floor(y);
//
//        double res = Math.ceil(x) - Math.floor(y);
//
//        System.out.println("Ceil of a: "+ceilValue);
//        System.out.println("Floor of b: "+floorValue);
//        System.out.println("Difference: " +res);
//        sc.close();
//    }


//      -------------------------------


//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter a: ");
//        double a = sc.nextDouble();
//        System.out.println("Enter b: ");
//        double b = sc.nextDouble();
//        System.out.println("Enter c: ");
//        double c = sc.nextDouble();
//                                                              // Heron's formula (Triangle)
//        double s = (a +b +c) /2;
//        System.out.println("semi perimeter (s): "+s);
//
//        double area = Math.sqrt(s *(s -a) * (s -b) * (s -c));
//        System.out.printf("Area: %.2f\n",area);
//        sc.close();
//    }


//      -------------------------------


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a: ");
        int a = sc.nextInt();
        System.out.println("Enter b: ");
        int b = sc.nextInt();                                           // Greatest Common Divisor

        int x = a;   // store original values for later display
        int y = b;

//      find GCD using Euclidean algorithm (with while loop not BigInteger)
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        System.out.println("GCD of "+x+ " and " +y+ " is: "+a);

//      Convert to BigInteger to use gcd() method

//        BigInteger num1 = BigInteger.valueOf(a);    // -> converts integer a to a BigInteger object
//        BigInteger num2 = BigInteger.valueOf(b);
//        BigInteger gcd = num1.gcd(num2);            // .gcd(num2) finds the gcd of both numbers
//        System.out.println("GCD = "+gcd);

    }

}