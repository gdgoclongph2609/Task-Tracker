import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task>
            tasks;

    private FileHandler
            fileHandler;

    public TaskManager() {

        fileHandler =
                new FileHandler();

        tasks =
                fileHandler
                        .loadTasks();

    }

    public void addTask(
            String description
    ) {

        int id =
                tasks.size()
                        + 1;

        Task task =
                new Task(

                        id,

                        description,

                        "todo"

                );

        tasks.add(
                task
        );

        fileHandler
                .saveTasks(
                        tasks
                );

    }

    public void updateTask(
            int id,
            String description
    ) {

        for (
                Task task
                :
                tasks
        ) {

            if (
                    task.getId()
                            == id
            ) {

                task.setDescription(
                        description
                );

            }

        }

        fileHandler
                .saveTasks(
                        tasks
                );

    }

    public void deleteTask(
            int id
    ) {

        for (
                int i = 0;
                i < tasks.size();
                i++
        ) {

            if (
                    tasks
                            .get(i)
                            .getId()
                            == id
            ) {

                tasks.remove(
                        i
                );

                break;

            }

        }

        fileHandler
                .saveTasks(
                        tasks
                );

    }

    public void markDone(
            int id
    ) {

        for (
                Task task
                :
                tasks
        ) {

            if (
                    task.getId()
                            == id
            ) {

                task.setStatus(
                        "done"
                );

            }

        }

        fileHandler
                .saveTasks(
                        tasks
                );

    }

    public void markInProgress(
            int id
    ) {

        for (
                Task task
                :
                tasks
        ) {

            if (
                    task.getId()
                            == id
            ) {

                task.setStatus(
                        "in-progress"
                );

            }

        }

        fileHandler
                .saveTasks(
                        tasks
                );

    }

    public void listTasks() {

        for (
                Task task
                :
                tasks
        ) {

            System.out.println(
                    task
            );

        }

    }

}