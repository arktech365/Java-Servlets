package com.sena.proyecto.controller;

import com.sena.proyecto.dao.UsuarioDAO;
import com.sena.proyecto.model.Usuario;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet(name = "UsuarioServlet", urlPatterns = {"/usuarios"})
public class UsuarioServlet extends HttpServlet {
    
    private UsuarioDAO usuarioDAO;

    @Override
    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    // MÉTODO GET - para listar y mostrar formularios
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "listar";
        }

        switch (action) {
            case "nuevo":
                mostrarFormulario(request, response);
                break;
            case "editar":
                editarUsuario(request, response);
                break;
            case "eliminar":
                eliminarUsuario(request, response);
                break;
            default:
                listarUsuarios(request, response);
                break;
        }
    }

    // MÉTODO POST - para procesar formularios
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");

        if ("guardar".equals(action)) {
            guardarUsuario(request, response);
        } else if ("actualizar".equals(action)) {
            actualizarUsuario(request, response);
        }
    }

    private void listarUsuarios(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setAttribute("usuarios", usuarioDAO.listarUsuarios());
        RequestDispatcher dispatcher = request.getRequestDispatcher("/vistas/lista-usuarios.jsp");
        dispatcher.forward(request, response);
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/vistas/form-usuario.jsp");
        dispatcher.forward(request, response);
    }

    private void editarUsuario(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Usuario usuario = usuarioDAO.buscarPorId(id);
        request.setAttribute("usuario", usuario);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/vistas/form-usuario.jsp");
        dispatcher.forward(request, response);
    }

    private void guardarUsuario(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getParameter("nombre"));
        usuario.setApellido(request.getParameter("apellido"));
        usuario.setEmail(request.getParameter("email"));
        usuario.setPassword(request.getParameter("password"));
        usuario.setRol(request.getParameter("rol"));
        usuario.setEstado("1".equals(request.getParameter("estado")));

        usuarioDAO.insertarUsuario(usuario);
        response.sendRedirect("usuarios");
    }

    private void actualizarUsuario(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        Usuario usuario = new Usuario();
        usuario.setId(Integer.parseInt(request.getParameter("id")));
        usuario.setNombre(request.getParameter("nombre"));
        usuario.setApellido(request.getParameter("apellido"));
        usuario.setEmail(request.getParameter("email"));
        usuario.setPassword(request.getParameter("password"));
        usuario.setRol(request.getParameter("rol"));
        usuario.setEstado("1".equals(request.getParameter("estado")));

        usuarioDAO.actualizarUsuario(usuario);
        response.sendRedirect("usuarios");
    }

    private void eliminarUsuario(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        usuarioDAO.eliminarUsuario(id);
        response.sendRedirect("usuarios");
    }
}