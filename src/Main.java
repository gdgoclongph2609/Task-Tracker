public class Main {

    public static void main(
            String[] args
    ) {

        TaskManager manager =
                new TaskManager();

        manager.addTask(
                "Buy milk"
        );

        manager.addTask(
                "Study Java"
        );

        manager.markDone(
                1
        );

        manager.updateTask(
                2,
                "Study OOP"
        );

        manager.listTasks();

    }

}