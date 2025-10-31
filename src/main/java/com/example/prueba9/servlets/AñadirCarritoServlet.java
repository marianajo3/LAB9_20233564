package com.example.prueba9.servlets;

import com.example.prueba9.daos.CarritoItemDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "AnadirCarritoServlet", urlPatterns = {"/AnadirCarritoServlet"})
public class AñadirCarritoServlet extends HttpServlet {

    private final CarritoItemDAO carritoDao = new CarritoItemDAO();

    private boolean checkLogin(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("idUsuario") == null) {
            request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
            return false;
        }
        return true;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!checkLogin(request, response)) return;

        HttpSession session = request.getSession();
        int idUsuario = (int) session.getAttribute("idUsuario");

        try {
            int idProducto = Integer.parseInt(request.getParameter("idProducto"));
            carritoDao.anadirOActualizarCarrito(idUsuario, idProducto);
            response.sendRedirect(request.getContextPath() + "/CarritoServlet");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/ProductoServlet?error=carrito");
        }
    }
}
