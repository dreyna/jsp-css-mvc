
package com.ep.daoImpl;

import com.ep.config.Conexion;
import com.ep.dao.ProductoDao;
import com.ep.entity.Producto;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Docente
 */
public class ProductoDaoImpl implements ProductoDao{
private PreparedStatement ps;
private ResultSet rs;
private Connection cx;

    @Override
    public int create(Producto p) {
        String SQL ="INSERT INTO producto(nombre, precio, stock) VALUES(?,?,?)";
        int x = 0;
        try {
            cx = Conexion.getConexion();
            ps = cx.prepareStatement(SQL);
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            x = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al crear: "+e);
        }
        return x;
    }

    @Override
    public int update(Producto p) {
        String SQL ="UPDATE producto SET nombre=?, precio=?, stock=? WHERE idproducto=?";
        int x = 0;
        try {
            cx = Conexion.getConexion();
            ps = cx.prepareStatement(SQL);
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getIdproducto());
            x = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar: "+e);
        }
        return x;
    }

    @Override
    public int delete(int id) {
        String SQL ="DELETE FROM producto WHERE idproducto=?";
        int x = 0;
        try {
            cx = Conexion.getConexion();
            ps = cx.prepareStatement(SQL);
            ps.setInt(1, id);
            x = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar: "+e);
        }
        return x;
    }

    @Override
    public Producto read(int id) {
       String SQL ="SELECT *FROM producto WHERE idproducto=?";
        Producto p = new Producto();
        try {
            cx = Conexion.getConexion();
            ps = cx.prepareStatement(SQL);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            while(rs.next()){
                p.setIdproducto(rs.getInt("idproducto"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar por ID: "+e);
        }
        return p; 
    }

    @Override
    public List<Producto> readAll() {
        String SQL ="SELECT *FROM producto";
        List<Producto> lista = new ArrayList<>();
        try {
            cx = Conexion.getConexion();
            ps = cx.prepareStatement(SQL);
            rs = ps.executeQuery();
            while(rs.next()){
                Producto p = new Producto();
                p.setIdproducto(rs.getInt("idproducto"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar productos: "+e);
        }
        return lista; 
    }
    
}
