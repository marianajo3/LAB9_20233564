package com.example.prueba9.servlets;

import com.example.prueba9.daos.ProductoDAO;
import com.example.prueba9.DTOs.ProductoCreacionDTO;
import java.io.IOException;
import java.math.BigDecimal;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    ProductoDAO productoDao = new ProductoDAO();

    private boolean checkLogin(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("idUsuario") == null) {
            // 🔹 Aquí usamos forward, NO redirect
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

        request.setAttribute("listaProductos", productoDao.listarProductos(idUsuario));
        request.getRequestDispatcher("/WEB-INF/productos.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!checkLogin(request, response)) return;

        try {
            ProductoCreacionDTO dto = new ProductoCreacionDTO();
            dto.setIdCategoria(Integer.parseInt(request.getParameter("idCategoria")));
            dto.setNombre(request.getParameter("nombre"));
            dto.setDescripcion(request.getParameter("descripcion"));
            dto.setPrecio(new BigDecimal(request.getParameter("precio")));
            dto.setStock(Integer.parseInt(request.getParameter("stock")));

            boolean exito = productoDao.crear(dto);

            if (exito) {
                response.sendRedirect(request.getContextPath() + "/ProductoServlet");
            } else {
                request.setAttribute("error", "Error al guardar el producto.");
                doGet(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al crear producto: " + e.getMessage());
            doGet(request, response);
        }
    }
}
