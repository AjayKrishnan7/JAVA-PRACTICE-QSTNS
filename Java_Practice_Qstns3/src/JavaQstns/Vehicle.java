package JavaQstns;

import javax.swing.*;

class Vehicle {

    String fuel;
    int speed;

    public Vehicle(String fuel,int speed)
    {
        this.fuel=fuel;
        this.speed=speed;
    }

    void displayInfo(){

        System.out.print(" fuel "+fuel+" speed "+speed);

    }

    public static void main(String[] args) {

        Vehicle[] v={new car("Petrol",180,4), new Truck("Diesel",120,10.5), new ElectricCar("Electric",200,4,450)};

        for(int i=0;i<v.length;i++)
        {
            System.out.println(v[i]);
        }
    }
}

class car extends Vehicle
{
    int door;
    car(String fuel,int speed,int door)
    {
        super(fuel, speed);
        this.door=door;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.print("Door"+door);
    }

    @Override
    public String toString() {
        return "car{" +
                "door=" + door +
                ", fuel='" + fuel + '\'' +
                ", speed=" + speed +
                '}';
    }
}

class Truck extends Vehicle
{
    double loadCapacity;
    Truck(String fuel,int speed,double loadCapacity)
    {
        super(fuel, speed);
        this.loadCapacity=loadCapacity;
    }

    @Override
    void displayInfo()
    {
        super.displayInfo();
        System.out.println("LoadCapacity"+loadCapacity);
    }

    @Override
    public String toString() {
        return "Truck{" +
                "loadCapacity=" + loadCapacity +
                ", fuel='" + fuel + '\'' +
                ", speed=" + speed +
                '}';
    }
}

class ElectricCar extends car
{
    int battery;
    ElectricCar(String fuel,int speed,int door,int battery)
    {
        super(fuel,speed,door);
        this.battery=battery;
    }

    @Override
    void displayInfo()
    {
        super.displayInfo();
        System.out.println("Battery Range"+battery);
    }

    @Override
    public String   toString() {
        return "ElectricCar{" +
                "battery=" + battery +
                ", door=" + door +
                ", fuel='" + fuel + '\'' +
                ", speed=" + speed +
                '}';
    }
}

