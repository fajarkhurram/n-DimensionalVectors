package Vector;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class Vector implements Cloneable, Iterable<Double>{

    //creating list to add co-ordinates of vector
    private List<Double> cords = new ArrayList<>();

    //default constructor
    public Vector(){
    }

    //constructor to add co-ordinates in list of n- dimensional vector
    public  Vector(int n){
        for(int i = 0 ; i < n ; i++ ) {
            cords.add(0.0);
        }
    }

    //to get the whole list of vector
    public List<Double> getCords(){
        return cords;
    }

    public void addCords(double n){
        cords.add(n);
    }

    //get vector at index (i)
    public double getInstance(int i){
        return cords.get(i);
    }

    //set vector at index (i)
    public void setCords (int i , double n){
        cords.set(i,n);
    }

    public int length(){
        return cords.size();
    }

    public Vector addVector(Vector other){
        if(this.length() == other.length()){
            Vector vecSum = new Vector(this.length());
            for(int i = 0 ; i < this.length() ; i++){
                double sum = this.getInstance(i) + other.getInstance(i);
                vecSum.setCords(i,sum);
            }
            return vecSum;
        }
        throw new IllegalArgumentException("Vector must have same direction");
    }

    @Override
    public Vector clone(){
        Vector copy = new Vector(this.length());
        for(int i = 0 ; i < this.length() ; i++){
            copy.setCords(i, this.getInstance(i));
        }
        return copy;
    }

    @Override
    public String toString (){
        return cords.toString();
    }

    @Override
    public boolean equals(Object obj){

        //if obj and Vector are in the same location in memory
        if(this == obj){
            return true;
        }

        //if object is not in same memory
        if(!(obj instanceof  Vector)){
            return false;
        }

        //safely type casting other object in Type vector and compare cords
        Vector other = (Vector) obj;
        return this.cords.equals(other.cords);
    }

    @Override
    public Iterator<Double> iterator(){
        return cords.iterator();  //it will automatically iterate in for each loop
        //we will just name it
    }



}
