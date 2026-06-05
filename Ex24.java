//creating a matrix in java usin 2D arrray
public class Ex24 {
    public static void main(String[] args) {
        int[][] mat={{10,20,30},{40,50,60},{70,80,90}};
        //System.out.println(mat[1][2]);particular element printing
        for (int i = 0; i < 3; i++) {
            int sum=0;
            for (int j = 0; j < 3; j++) {

            sum+=mat[j][i];//sum of each row of matrix
            //System.out.print(mat[j][i]+ " ");for transpose of matrix
            //System.out.print(mat[i][j]+ " ");for actual  matrix
            }
            System.err.println(sum);
        }
    }
}
