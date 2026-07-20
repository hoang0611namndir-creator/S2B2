package com.example.demo.repositories;

import com.example.demo.models.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {

        tasks.add(new Task(1,"Task1","Description1","HIGH",1));
        tasks.add(new Task(2,"Task2","Description2","LOW",1));
        tasks.add(new Task(3,"Task3","Description3","MEDIUM",2));
        tasks.add(new Task(4,"Task4","Description4","HIGH",2));
        tasks.add(new Task(5,"Task5","Description5","LOW",2));
        tasks.add(new Task(6,"Task6","Description6","HIGH",3));
        tasks.add(new Task(7,"Task7","Description7","LOW",3));
        tasks.add(new Task(8,"Task8","Description8","MEDIUM",1));
        tasks.add(new Task(9,"Task9","Description9","HIGH",2));
        tasks.add(new Task(10,"Task10","Description10","LOW",3));

    }

    public List<Task> findAll() {
        return tasks;
    }

}
