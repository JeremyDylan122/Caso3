package com.caso3.demo.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.caso3.demo.Model.Task;
import com.caso3.demo.Service.TaskService;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1")
public class TaskController {

    private final TaskService servicio;

    @GetMapping("/tasks")
    public List<Task> obtenerTareas(){
        return servicio.obtenerTareas();
    }

    @GetMapping("/tasks/{id}")
    public Task obtenerTaskPorId(@PathVariable int id){
        return servicio.obtenerTaskPorId(id);
    }

    @PostMapping("/tasks")
    public ResponseEntity<Task> agregarTask(@RequestBody Task task){
        return ResponseEntity.status(201).body(servicio.agregarTask(task));
    }

    @PutMapping("/tasks/{id}")
    public boolean actulizarEstado(@PathVariable int id, @RequestBody Map<String, Boolean>body){
        return servicio.actulizarEstadoTask(body.get("estado"), id);
    }

    @DeleteMapping("/tasks/{id}")
    public boolean eliminarTask(@PathVariable int id){
        return servicio.eliminarTask(id);
    }

}
