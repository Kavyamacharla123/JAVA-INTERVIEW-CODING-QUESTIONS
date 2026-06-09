import java.io.*;
import java.util.Scanner;
public class ReadingDataFromFile {
    public static void main(String[] args) {
        //Reading of data from file
        try {
            File file=new File("demo7.txt");
            Scanner reader=new Scanner(file);
            while(reader.hasNextLine()){
                String data=reader.nextLine();
                System.out.println(data);
            }
            reader.close();
        } catch(IOException e) {
            System.out.println("File not Found ");
        }
    }
}
