

public class Main {
    public static void main(String[] args) {

        RentalSystem rs= new RentalSystem();
        Car c1 = new Car(001,"Mahindra","Thar",1500);
        Car c2 = new Car(002,"Suzuki","Wagon-R",800);
        Car c3= new Car(003,"Audi","A4 Sedan",2000);
        rs.addCar(c1);
        rs.addCar(c2);
        rs.addCar(c3);
        rs.menu();
    }
}