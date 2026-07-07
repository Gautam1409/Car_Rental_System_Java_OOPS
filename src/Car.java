public class Car {
    private final int car_Id;
    private final String Brand;
    private final String Model;
    private final double basepriceperday;
    private boolean isAvailable= true;

    public Car(int id,String brand,String model,double basepriceperday){
        this.car_Id=id;
        this.Brand=brand;
        this.Model=model;
        this.basepriceperday=basepriceperday;

    }
    public void rent(){
        this.isAvailable= false;
    }
    public void creturn() {
        this.isAvailable= true;
    }
    public boolean isAvailable(){
        return this.isAvailable;
    }

    public int getCar_Id() {
        return car_Id;
    }

    public String getBrand() {
        return Brand;
    }

    public String getModel() {
        return Model;
    }

    public double getBasepriceperday() {
        return basepriceperday;
    }
    @Override
    public String toString(){
        return "Car[ID:"+car_Id+" | brand:"+Brand+" | model:"+Model+" | per day cost:"+basepriceperday+"]";
    }
}
