
class InSufficientException extends Exception{
    public InSufficientException(String msg){
        //System.out.println("");
        super(msg);
    }
}
class BankAccount{
    String name;
    int inbal;
    public BankAccount(String name,int inbal){
     this.name=name;
     this.inbal=inbal;
    }
    public void withdraw(int amount)throws InSufficientException{
        if(amount>inbal){
             //System.out.println("Insufficient Amount");
             throw new InSufficientException("not having sufficient balance");
        }
        else{
        inbal-=amount;
        System.out.println("Amount debited Successfully");
        System.out.println("Balance is:"+this.inbal);
        }
    }
}
public class UserDefinedExcepEx1 {
    public static void main(String[] args) {
       BankAccount bobj=new BankAccount("kavya",10000);
       try{
       bobj.withdraw(15000);
       }
       catch(InSufficientException e){
        System.out.println("Exception Occured"+e);
       }
       finally{
        System.out.println("Thank you visit again");
       }
    }
}
