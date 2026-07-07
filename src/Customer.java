public class Customer {
    private final int cus_id;
    private final String cus_name;

    public Customer(String cus_name,int cus_id){
        this.cus_id=cus_id;
        this.cus_name=cus_name;
    }

    public int getCus_id() {
        return cus_id;
    }

    public String getCus_name() {
        return cus_name;
    }
    @Override
    public String toString(){
        return "Customer[ID: "+(cus_id+1)+" | name: "+cus_name+"]";
    }
}
