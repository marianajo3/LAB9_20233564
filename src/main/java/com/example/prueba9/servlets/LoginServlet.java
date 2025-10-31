package com.example.prueba9.servlets;

import com.example.prueba9.beans.Usuario;
import com.example.prueba9.daos.UsuarioDAO;
import com.example.prueba9.util.SecurityUtil;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    // 👉 Muestra el formulario de login (GET)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Si ya hay sesión, redirige a productos
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("idUsuario") != null) {
            response.sendRedirect(request.getContextPath() + "/ProductoServlet");
            return;
        }

        // Si no está logueado, muestra el formulario
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    // 👉 Procesa el login (POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UsuarioDAO usuarioDao = new UsuarioDAO();
        Usuario usuario = usuarioDao.getUsuarioByEmail(email);

        if (usuario != null) {
            String inputHash = SecurityUtil.sha256(password);

            if (inputHash.equals(usuario.getPassword_hash()) && "ACTIVO".equals(usuario.getEstado())) {

                HttpSession session = request.getSession(true);
                session.setAttribute("idUsuario", usuario.getId_usuario());
                session.setAttribute("nombreUsuario", usuario.getNombres());

                response.sendRedirect(request.getContextPath() + "/ProductoServlet");
                return;
            }
        }

        // Si no pasa la validación
        request.setAttribute("error", "Credenciales inválidas o cuenta bloqueada.");
        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    // 👉 Cierra sesión (opcional, útil para tu app)
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/LoginServlet");
    }
}
