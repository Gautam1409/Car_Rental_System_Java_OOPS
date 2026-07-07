import java.util.ArrayList;
import java.util.Scanner;

public class RentalSystem {
    private ArrayList<Car> cars;
    private ArrayList<Customer> customers;
    private ArrayList<Rental> rentals;

    public RentalSystem(){
        cars=new ArrayList<>();
        customers= new ArrayList<>();
        rentals = new ArrayList<>();
    }

    public void addCar(Car c){
        cars.add(c);
    }
    public void addCustomer(Customer cus){
        customers.add(cus);
    }

    public void rentCar(Car c,Customer cus,int days,double rent){
            c.rent();
            rentals.add(new Rental(c,cus,rent,days));
    }

    public void returnCar(Car c){

        Rental rentaltoremove = null;
        for (Rental rental : rentals) {
            if(rental.getCar()==c) {
                rentaltoremove = rental;

                break;
            }
        }
        if(rentaltoremove == null){
            System.out.println("System error: rental record missing");
            return;
        }

        System.out.println(rentaltoremove.getCustomer()+"\n"+rentaltoremove.getCar()+"\nRented for:"+rentaltoremove.getDays()+
                " days and rent: "+rentaltoremove.getRentPrice()+"\n returned successfully!!");
        rentals.remove(rentaltoremove);
        c.creturn();
    }

    public void menu(){
        int selectedId;
        Car seletedCar;
        Scanner sc=new Scanner(System.in);
        int ch;

        do{
            System.out.println("-----------CAR RENTAl SYSTEM------------");    //printing menu
            System.out.println("1.Rent Car");
            System.out.println("2.Return Car");
            System.out.println("3.Exit");
            System.out.print("Enter a index: ");
            ch= sc.nextInt(); sc.nextLine();

            switch(ch){
                case 1:
                    System.out.print("----------Renting a Car----------\nEnter your name: ");
                    String name=sc.nextLine();

                    Customer newcustomer = new Customer(name, customers.size()+1);     //creating a customer
                    customers.add(newcustomer);


                    if(!isprinted()) break;                  //break if no car available to rent else  print cars


                    while(true) {
                        System.out.println("Enter the ID of the car you like:");
                        selectedId = sc.nextInt();sc.nextLine();

                        seletedCar = checkCarId(selectedId);             //check is car with id is available

                        if(seletedCar!=null && seletedCar.isAvailable() ) break;                     //if available then break the while loop

                        System.out.println("Invalid Id entered,Try again");          //if not available then repeat
                    }


                        System.out.println("Enter the days for rent:");
                        int days=sc.nextInt();sc.nextLine();

                        double totalrent= (seletedCar.getBasepriceperday() * days) ;

                        System.out.println("------------Rent details------------");
                        System.out.println(newcustomer);
                        System.out.println(seletedCar);
                        System.out.println("Renting for days: "+days);
                        System.out.println("Total rent:"+totalrent);

                        while(true){
                            System.out.println("Confirm to buy(yes/no):");
                            String res = sc.nextLine();

                            if (res.equalsIgnoreCase("yes")) {
                                rentCar(seletedCar, newcustomer, days, totalrent);   //Add new rental
                                System.out.println("Car Rented Successfully");
                                break;
                            } else if (res.equalsIgnoreCase("no")) {
                                System.out.println("Rental cancelled.");
                                break;
                            } else System.out.println("Invalid Input,Try again");
                        }

                        break;

                case 2:
                    System.out.println("----------Returning a Car--------");
                    while(true) {
                        System.out.println("Enter your car-Id:");
                        selectedId=sc.nextInt();sc.nextLine();
                        seletedCar= checkCarId(selectedId);

                        if(seletedCar!=null && !seletedCar.isAvailable()) {
                            returnCar(seletedCar);
                            break;                     //if available then break the while loop
                        }

                        System.out.println("Invalid Id entered,Try again");
                    }
                    break;

                case 3:break;
                default:
                    System.out.println("Invalid index chosen,Try again");
            }

        }while(ch!=3);
    }
    public boolean isprinted(){
        int count=0;
        for (Car car : cars) {
            if(car.isAvailable()) {
                 System.out.println(car);
                 count++;
            }
        }
        if(count==0) {
                System.out.println("No cars available for rent");
                return false;
        }else return true;
    }
    public Car checkCarId(int carId){
        for (Car car : cars) {
            if(car.getCar_Id()==carId) return car;
        }
        return null;
    }
}
