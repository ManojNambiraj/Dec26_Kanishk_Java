package org.example.OOPs;

public class Car {
    int year;
    int price;
    int no_sheets;
    String fuel;

    Car(int yr, int amt, int sheets, String type){ // Parameterised Constructor
        this.year = yr;
        this.price = amt;
        this.no_sheets = sheets;
        this.fuel = type;
    }

    static void main(String[] args) {
        Car bmw = new Car(1999, 2000000, 5, "petrol");
        Car volvo = new Car(2010, 4500000, 7, "EV");

        System.out.print("BMW --> Year: " + bmw.year + " Price: " + bmw.price + " NoSheets: " + bmw.no_sheets + " Fuel: " + bmw.fuel);
        System.out.print("\nVolvo --> Year: " + volvo.year + " Price: " + volvo.price + " NoSheets: " + volvo.no_sheets + " Fuel: " + volvo.fuel);
    }
}
