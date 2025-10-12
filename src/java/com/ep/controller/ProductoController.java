package com.ep.controller;

import com.ep.dao.ProductoDao;
import com.ep.daoImpl.ProductoDaoImpl;
import com.ep.entity.Producto;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 *
 * @author Docente
 */
public class ProductoController extends HttpServlet {
private ProductoDao dao =new ProductoDaoImpl();
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String opcion = request.getParameter("opcion");
        if(opcion==null || opcion.equals("")){
            opcion = "list";
        }
        switch(opcion){
            case "new" -> {
                Producto producto = new Producto();
                request.setAttribute("producto", producto);
                request.setAttribute("opcion", "insert");
                request.getRequestDispatcher("form.jsp").forward(request, response);
                }
            case "edit"->{
                int id = Integer.parseInt(request.getParameter("id"));
                Producto producto = dao.read(id);
                request.setAttribute("producto", producto); 
                request.setAttribute("opcion", "update");
                request.getRequestDispatcher("form.jsp").forward(request, response);
                }
            case "delete" -> {
                dao.delete(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect(request.getContextPath() + "/productos"); 
               }
            default -> {
                List<Producto> lista = dao.readAll();
                request.setAttribute("datos", lista);
                request.getRequestDispatcher("prod.jsp").forward(request, response);
            }
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); response.setCharacterEncoding("UTF-8");
        String opcion = request.getParameter("opcion");
        String nombre = request.getParameter("nombre");
        double precio =  request.getParameter("precio") == null ? 0 : Double.parseDouble(request.getParameter("precio"));
        int stock = request.getParameter("stock") == null ? 0 : Integer.parseInt(request.getParameter("stock"));
        String id = request.getParameter("id");

        if ("insert".equals(opcion)) {
            dao.create(new Producto(0, nombre, precio, stock));
        } else if ("update".equals(opcion)) {
            dao.update(new Producto(Integer.parseInt(id), nombre, precio, stock));
        }
        response.sendRedirect(request.getContextPath() + "/productos");
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
