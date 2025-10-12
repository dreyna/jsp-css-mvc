/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ep.dao;

import com.ep.entity.Producto;
import java.util.List;

/**
 *
 * @author Docente
 */
public interface ProductoDao {
    int create(Producto p);
    int update(Producto p);
    int delete(int id);
    Producto read(int id);
    List<Producto> readAll();
}
