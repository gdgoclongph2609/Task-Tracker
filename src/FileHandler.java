import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private final String FILE =
            "tasks.json";

    public void saveTasks(
            ArrayList<Task> tasks
    ) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(
                                    FILE
                            )
                    );

            for (
                    Task task
                    :
                    tasks
            ) {

                writer.write(
                        task.toString()
                );

                writer.newLine();

            }

            writer.close();

        }

        catch (
                IOException e
        ) {

            System.out.println(
                    "Save failed"
            );

        }

    }

    public ArrayList<Task>
    loadTasks() {

        ArrayList<Task> tasks =
                new ArrayList<>();

        File file =
                new File(
                        FILE
                );

        if (
                !file.exists()
        ) {

            return tasks;

        }

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(
                                    FILE
                            )
                    );

            String line;

            while (
                    (
                            line =
                                    reader.readLine()
                    )
                            != null
            ) {

                String[] data =
                        line.split(
                                ";"
                        );

                Task task =
                        new Task(

                                Integer.parseInt(
                                        data[0]
                                ),

                                data[1],

                                data[2]

                        );

                tasks.add(
                        task
                );

            }

            reader.close();

        }

        catch (
                Exception e
        ) {

            System.out.println(
                    "Load failed"
            );

        }

        return tasks;

    }

}