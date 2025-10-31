<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%-- Verifica si la sesión existe y tiene el nombre de usuario --%>
<%
    String nombreUsuario = (String) session.getAttribute("nombreUsuario");
    String tituloDinamico = (nombreUsuario != null) ? "Tienda - " + nombreUsuario : "Tienda";
%>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <a class="navbar-brand" href="<%= request.getContextPath() %>/ProductoServlet">
        <%= tituloDinamico %>
    </a>
    <div class="collapse navbar-collapse">
        <ul class="navbar-nav mr-auto">
            <li class="nav-item">
                <a class="nav-link" href="<%= request.getContextPath() %>/ProductoServlet">Productos</a>
            </li>
            <li class="nav-item">
                <a class="nav-link" href="<%= request.getContextPath() %>/CarritoServlet">Carrito</a>
            </li>
        </ul>
        <ul class="navbar-nav ml-auto">
            <li class="nav-item">
                <a class="btn btn-outline-danger" href="<%= request.getContextPath() %>/LogoutServlet">
                    Cerrar Sesión
                </a>
            </li>
        </ul>
    </div>
</nav>