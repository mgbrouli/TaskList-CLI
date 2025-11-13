import java.util.List;

public class Services {

    private final Repository repository = new Repository();
    


    public String add(int id, String task, String status){

        TaskModel newTask = new TaskModel();

        newTask.id = id;
        newTask.task = task;
        newTask.status = status;

        repository.save(newTask);

        return String.format("Task added sucessfully (ID: %d%n) + (STATUS: %s)",id, status + task);
    }

    public String update(int id, String task){
        String conteudoJson = "{"
                            + "\"ID\":\"1\","
                            + "\"task\": \"Fulano de Tal\""
                            + "}";

        }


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
