package org.example.methods;

public class MyOverloading {
    int add(int a, int b){
        return a + b;
    }

    int add(int a, int b, int c){
        return a + b + c;
    }

    double add(int a, int b, double c){
        return a + b + c;
    }

    double add(double a,double b){
        return a + b;
    }

    static void main(String[] args) {

        MyOverloading obj = new MyOverloading();

        System.out.println(obj.add(10,2));
        System.out.println(obj.add(10,2,3));
        System.out.println(obj.add(10.5, 5.6));
        System.out.println(obj.add(5, 6, 7.2));
    }
}
