package main.SerializationPkg;
import java.io.*;
import java.sql.SQLOutput;

public class SerializationSample {
    public static void main(String[] args) {
        Veichle polo = new Veichle("Volkswagen","poloGT",2021);
        try {
            FileOutputStream fileout = new FileOutputStream("polo.ser");
            ObjectOutputStream out= new ObjectOutputStream(fileout) ;
            out.writeObject(polo);
            out.close();
            fileout.close();
        } catch ( IOException e) {
            e.printStackTrace();
        }

        System.out.println("Serialized data saved in polo.ser");

    }
}
