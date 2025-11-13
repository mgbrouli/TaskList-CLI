import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Repository {

    private String fileName = "taskCli.json";

    public void save(TaskModel model) {
        String conteudoJson = "{"
                + "\"ID\":\"" + model.getId() + "\","
                + "\"TASK\": \"" + model.getTask() + "\","
                + "\"STATUS\": \"" + model.getStatus() + "\""
                + "}";

        try (

                FileWriter fileWriter = new FileWriter(fileName, true);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {

            bufferedWriter.newLine();
            bufferedWriter.write(conteudoJson);

        } catch (IOException e) {
            System.err.println("Erro ao executar o codigo" + e.getMessage());
        }
    }
}
