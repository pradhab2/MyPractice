package main.SerializationPkg;

import java.io.*;

public class DeSerializationSample {
    public static void main(String[] args) {
        Veichle polo = null;

        try{
            FileInputStream filein= new FileInputStream("polo.ser");
            ObjectInputStream ins = new ObjectInputStream(filein);
            polo= (Veichle) ins.readObject();
            ins.close();
            filein.close();

        }
        catch(IOException e){
            e.printStackTrace();
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        System.out.println(polo.model);
    }
}
