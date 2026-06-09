class StockOutOfBoundException extends Exception{
    public StockOutOfBoundException(String msg){
         super(msg);
    }
}
class EcommerceExample{
    String name;
    int stock;
    public EcommerceExample(String name,int stock){
     this.name=name;
     this.stock=stock;
    }
    public void addToCart(int quantity)throws StockOutOfBoundException{
        if(quantity>stock){
            throw new StockOutOfBoundException("Doesn't have a sufficient stock");
        }
        else{
            stock-=quantity;
            System.out.println("Product Added to cart Successfully");
            System.out.println("Remaining stock:"+stock);
        }

    }
}
public class UserDefinedExcepEx3 {
    public static void main(String[] args) {
        EcommerceExample eobj=new EcommerceExample("kavya",5);
        try{
        eobj.addToCart(3);
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally{
            System.out.println("Thank you for using this application");
        }
    }
}
