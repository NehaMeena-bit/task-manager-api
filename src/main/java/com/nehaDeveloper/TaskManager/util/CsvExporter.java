package com.nehaDeveloper.TaskManager.util;

import com.nehaDeveloper.TaskManager.entity.Task;

import java.io.PrintWriter;
import java.util.List;

public class CsvExporter {

    public static void exportTasks(PrintWriter writer, List<Task> tasks) {

        writer.println("ID,Title,Description,Priority,Status");

        for (Task task : tasks) {

            writer.println(
                    task.getId() + "," +
                            task.getTitle() + "," +
                            task.getDescription() + "," +
                            task.getPriority() + "," +
                            task.getStatus()
            );
        }
    }
}