class InvalidAgeException extends Exception{

    public InvalidAgeException(String msg) {
      super(msg);
    }
  
}

class VotingSystem{

  public void checkAge(int age)throws  InvalidAgeException{
        if(age<18){
            throw  new InvalidAgeException("Not eligible for vote");
        }
        else{
            System.out.println("Eligible to vote");
        }
  }
}


public class UserDefinedExcepEx2 {
    public static void main(String[] args) {
        VotingSystem vsobj=new VotingSystem();
        try{
        vsobj.checkAge(7);
        }
        catch(Exception e){
            System.out.println(e);
            //e.printStackTrace();
        }
    }
}
