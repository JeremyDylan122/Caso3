package com.caso3.demo.Repository;


import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.caso3.demo.Model.Task;

@Repository
public class TaskRepository {

    private List<Task> tareas = new ArrayList<>();

    private TaskRepository(){

        tareas.add(new Task(1, "Formular crud","Se inica crud con diferentes validaciones",false));
        tareas.add(new Task(2, "Formular model","Se inica model y se finaliza",true));
        tareas.add(new Task(3, "Formular controller","se inicia y finaliza controller",true));

    }

    public List<Task> getAllTasks(){
        return tareas;
    }

    public Task getTaskById(int id){
        return tareas.stream().filter(Task ->Task.getId()==id).findFirst().orElse(null);
    }

    public Task addTask(Task task){
        tareas.add(task);
        return task;
    }


        public boolean updateEstadoTask(boolean estado, int id){
        Task taskBuscada = getTaskById(id);
        if (taskBuscada != null) {
            taskBuscada.setEstado(estado);
            return true;
        }
        return false;
    }

    public boolean deleteTask(int id){
        Task taskBuscada= getTaskById(id);
        if (taskBuscada != null) {
            tareas.remove(taskBuscada);
            return true;
        }
        return false;
    }


}
