import java.util.ArrayList;
import java.util.List;

class Car{
    private String carId;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;



    public Car(String carId, String brand, String model, boolean isAvailable, double basePricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.isAvailable = true;
        this.basePricePerDay = basePricePerDay;
    }

    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public boolean isAvailable(){
        return isAvailable;
    }
    public void rent(){
         isAvailable=false;
    }
    public void returCar(){
        isAvailable=true;
    }
    public double calculatePrice(int rentalDays){
        return basePricePerDay*rentalDays;
    }
}

class Customer{
    private int customerId;
    private String name;

    public Customer(String name, int customerId) {
        this.name = name;
        this.customerId = customerId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

class Rental{
    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }
}

class CarRentalSystem {
    private List<Car> cars;
    private List<Customer> customers;
    private  List<Rental> rentals;

    public CarRentalSystem(List<Customer> customers, List<Car> cars, List<Rental> rentals) {
        customers=new ArrayList<>();
        cars=new ArrayList<>();
        rentals=new ArrayList<>();
    }

    public void addCar(Car car){
        cars.add(car);
    }
    public void addCustomer(Customer customer){
        customers.add(customer);
    }


}

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}