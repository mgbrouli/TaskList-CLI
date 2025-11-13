import java.util.List;

public class Services {

    private final Repository repository = new Repository();
    


    
    public void add(int id, String task, String status){

        TaskModel newTask = new TaskModel();
        newTask.taskModel(id, task, status);
        
        repository.save(newTask);

        String.format("Task added sucessfully (ID: %d%n) + (STATUS: %s)", newTask.getId(), newTask.getStatus());
    }


    

    public String update(int id, String task){
       
        


        return "Updated";
    }

    public String delete(int id){

        return "Deleted";
    }
    public String markInProgress(int id){


        return "in progress";
    }
    public String markDone(int id){

        return "done";

    }

    public List list(List<String> jsonList){

        return jsonList;
    }

}
