public class Home {
    public static class Vehicle {
        int seats;
        String name;

        Vehicle(int seats, String name) {
            this.seats = seats;
            this.name = name;
        }
    }

    public static class Car extends Vehicle{
        String oil;

        Car(int seats, String name, String oil) {
            super(seats, name);
            this.oil = oil;
        }
    }

    public static class ElectricCar extends Car{
        float battery;

        ElectricCar(int seats, String name, String oil, float battery) {
            super(seats, name, "No oil");
            this.battery = battery;
        }

        void getInfo() {
            System.out.println("Name: " + this.name);
            System.out.println("Seats: " + this.seats);
            System.out.println("Oil: " + this.oil);
            System.out.println("Battery: " + this.battery);
        }
    }
    public static void main(String[] args) {
        ElectricCar e1 = new ElectricCar(5, "Karan Juha", "dd", 90000);
        e1.getInfo();
    }
}