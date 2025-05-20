package tp09;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class DicoJava {
    public static void main(String[] args) {
    
        try(BufferedReader br = new BufferedReader(new FileReader("dev-00/src/tp09/"))) {
            StringBuilder resulte = new StringBuilder();
            String line = br.readLine();
            while(line != null) {
                resulte.append(line); 
                line = br.readLine();
            }
            System.out.println(resulte.toString());
        } catch(FileNotFoundException e) {
            System.out.println("File not found: "); e.printStackTrace();
        } catch(IOException e) {
            System.out.println("Reading error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
