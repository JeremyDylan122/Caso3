package com.caso3.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.caso3.demo.Model.Task;
import com.caso3.demo.Repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repositorio;

    public List<Task> obtenerTareas(){
        return repositorio.getAllTasks();
    }

    public Task obtenerTaskPorId(int id){
        if (id>0) {
             return repositorio.getTaskById(id);     
        }
        return null;
    }

    public Task agregarTask(Task task){
        if (task.getTitulo() != null && !task.getTitulo().isEmpty()) {
            return repositorio.addTask(task);
        }
        return null;
    }

    public boolean actulizarEstadoTask(boolean estado, int id){
         if (id>0) {
            Task taskBuscada = repositorio.getTaskById(id);
            if (taskBuscada != null) {
                taskBuscada.setEstado(estado);
                return repositorio.updateEstadoTask(estado, id);
            }
         }
        return false;
        
    }
    

    public boolean eliminarTask(int id){
        if (id>0) {
            return repositorio.deleteTask(id);
        }
        return false;
    }

}
