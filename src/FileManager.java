import java.io.*;
import java.util.Scanner;

public class FileManager {
    public static void saveBalance(double balance){
        try {
            FileWriter writer = new FileWriter("account.txt");
            writer.write(String.valueOf(balance));
            writer.close();
        } catch(IOException e){
            System.out.println("Error saving balance.");
        }
    }
    public static double loadBalance(){
        try {
            FileReader reader = new FileReader("account.txt");
            BufferedReader br = new BufferedReader(reader);
            String data = br.readLine();
            double balance = Double.parseDouble(data);
            br.close();
            return balance;
        } catch(IOException e){
            System.out.println("Error loading balance.");
            return 0.0;
        }
    }

    public static void saveTransaction(Transaction transaction){
//        try{
//            FileWriter writer = new FileWriter("transactions.txt", true);
//
//        }

    }
}
