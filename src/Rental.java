public class Rental {
    private final Car car;
    private final Customer customer;
    private final double rentPrice;
    private final int days;

    public Rental(Car car,Customer customer,double rentPrice,int days){
        this.car=car;
        this.customer=customer;
        this.days=days;
        this.rentPrice=rentPrice;
    }


    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getRentPrice() {
        return rentPrice;
    }

    public int getDays() {
        return days;
    }
}
