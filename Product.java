class Product implements Tax{
    private int Productid;
    private double Price;
    private double Quantity;

    public Product(int Productid, double Price, double Quantity){
        this.Productid = Productid;
        this.Price = Price;
        this.Quantity =Quantity;
    }

    @Override
    public double Taxcalculation(){
        return Price * Salestax;
    }

    public void display(){
        System.out.println("Product Id =" +Productid);
        System.out.println("Price =" +Price);
        System.out.println("Quantity = " +Quantity);
        System.out.println(Taxcalculation());
    }  
    
}
