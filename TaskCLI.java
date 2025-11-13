import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TaskCLI {
    public static void main(String[] args) {

        String id = "";
        String task = "";
       if(args[0] != null){
        id = args[0];
       }
       if(args[1] != null){
        task = args[1];
       }


       System.out.println("Argumento 1: "+ id + " Argumento 2: " + task);
       
    }
}
