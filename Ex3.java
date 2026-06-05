

public class Ex3 {
    public static void main(String[] args) {
        int Acat=12;
        int Bcat=3;
        int Mouse=5;
        int res_a=Math.abs(Acat-Mouse);
        int res_b=Math.abs(Bcat-Mouse);
        if(res_a>res_b){
            System.out.println("Cat B will catch the mouse");
        }
        else if(res_a<res_b){
            System.out.println("Cat A will catch the mouse");
        }
        else
            System.out.println("Mouse will sees the cats aand Escape");
    }
}
