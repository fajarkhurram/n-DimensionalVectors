package App;

import  Vector.Vector;

public class Program {
    public void run() {

        //Making first list of Vector
        Vector v1 = new Vector();
        v1.addCords(4.0);
        v1.addCords(5.0);
        v1.addCords(6.0);

        //Iterating using iterator method
        //(Iterator method is import if we want to use for each loop and iterate in list)
        System.out.println("FIRST LIST OF VECTOR");
        for (double v : v1) {
            System.out.println(v);
        }
        System.out.println("--------------");

        //Making second List of Vector
        Vector v2 = new Vector();
        v2.addCords(9.0);
        v2.addCords(3.0);

        System.out.println("Second list of vector");
        for(double v : v2){
            System.out.println( v);
        }
        System.out.println("--------------");

        //Making third List of Vector
        Vector v3 = new Vector();
        v3.addCords(5.0);
        v3.addCords(8.0);
        v3.addCords(1.0);

        System.out.println("third List of Vector");
        for(double v : v3){
            System.out.println(v);
        }
        System.out.println("--------------");


        //adding vectors
        try {
            Vector sum1 = new Vector();
            sum1 = v1.addVector(v2);
            System.out.println(sum1);
        } catch (IllegalArgumentException e) {
        System.out.println("CAnnot add Vectors :"+ e.getMessage());
    }
        try {
            Vector sum2 = new Vector();
            sum2 = v1.addVector(v3);
            System.out.println(sum2);
        } catch (IllegalArgumentException e) {
        System.out.println("CAnnot add Vectors :"+ e.getMessage());
    }
        try {
            Vector sum3 = new Vector();
            sum3 = v2.addVector(v3);
            System.out.println(sum3);
        } catch (IllegalArgumentException e) {
            System.out.println("CAnnot add Vectors :"+ e.getMessage());
        }


        //Cloning
        Vector copy = v3.clone();
        System.out.println("COPY OF VECTOR \n"+ copy);

        //Checking equality
        boolean flag = v2.equals(v3);
        System.out.println("Are v2 and v3 equal? "+ flag);

        boolean flag2 = v1.equals(v3);
        System.out.println("Are v1 and v3 equal? "+ flag2);

    }
}
