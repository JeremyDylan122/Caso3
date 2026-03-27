package com.caso3.demo.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Task {

    private int id;
    private String titulo;
    private String descripcion;
    private boolean estado;

}
