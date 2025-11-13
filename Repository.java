import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


public class Repository{

    
    private String fileName = "taskCli.json";
    

    FileWriter fileWriter = new FileWriter(fileName);

    BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

    

    public TaskModel save(TaskModel model){
        bufferedWriter.newLine();
        bufferedWriter.write(model);
        bufferedWriter.close();
    }



    
}
