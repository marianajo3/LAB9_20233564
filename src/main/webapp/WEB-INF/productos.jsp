<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.example.prueba9.DTOs.ProductoListadoDTO"%>

<jsp:include page="/WEB-INF/_navbar.jsp" />

<!DOCTYPE html>
<html>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  <title><%= (String) session.getAttribute("nombreUsuario") != null ? "Tienda - " + session.getAttribute("nombreUsuario") : "Tienda" %></title>
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
  <h1>Gestión de Productos</h1>

  <button class="btn btn-success mb-3" type="button" data-toggle="collapse" data-target="#formularioCreacion">
    + Crear Nuevo Producto
  </button>

  <div class="collapse" id="formularioCreacion">
    <div class="card card-body mb-4">
      <h3>Crear Producto</h3>
      <form action="${pageContext.request.contextPath}/ProductoServlet" method="POST">

        <div class="form-row">
          <div class="form-group col-md-2">
            <label>Categoría ID</label>
            <input type="number" class="form-control" name="idCategoria" required placeholder="Ej: 1">
          </div>
          <div class="form-group col-md-4">
            <label>Nombre</label>
            <input type="text" class="form-control" name="nombre" required>
          </div>
          <div class="form-group col-md-6">
            <label>Descripción</label>
            <input type="text" class="form-control" name="descripcion" required>
          </div>
        </div>
        <div class="form-row">
          <div class="form-group col-md-3">
            <label>Precio</label>
            <input type="number" step="0.01" class="form-control" name="precio" required>
          </div>
          <div class="form-group col-md-3">
            <label>Stock Inicial</label>
            <input type="number" class="form-control" name="stock" required>
          </div>
        </div>
        <button type="submit" class="btn btn-primary">Guardar Producto</button>
      </form>
    </div>
  </div>

  <h2 class="mt-4">Listado de Productos (Stock calculado)</h2>
  <table class="table table-bordered table-striped">
    <thead class="thead-dark">
    <tr>
      <th>ID</th>
      <th>Nombre</th>
      <th>Categoría</th>
      <th>Precio</th>
      <th>Stock Disp.</th>
      <th>Acción</th>
    </tr>
    </thead>
    <tbody>
    <%
      // Obtener la lista de DTOs del request (ProductoServlet)
      List<ProductoListadoDTO> listaProductos = (List<ProductoListadoDTO>) request.getAttribute("listaProductos");
      if (listaProductos != null) {
        for (ProductoListadoDTO p : listaProductos) {
    %>
    <tr>
      <td><%= p.getId() %></td>
      <td><%= p.getNombre() %></td>
      <td><%= p.getCategoriaNombre() %></td>
      <td>S/. <%= p.getPrecio() %></td>
      <td>
        <% if (p.getStock() <= 0) { %>
        <span class="badge badge-danger">AGOTADO</span>
        <% } else { %>
        <%= p.getStock() %>
        <% } %>
      </td>
      <td>
        <% if (p.getStock() > 0) { %>
        <a href="AnadirCarritoServlet?idProducto=<%= p.getId() %>" class="btn btn-sm btn-info">
          Añadir al Carrito
        </a>
        <% } else { %>
        <button class="btn btn-sm btn-secondary" disabled>No Stock</button>
        <% } %>
      </td>
    </tr>
    <%      }
    } else { %>
    <tr><td colspan="6">No se encontraron productos.</td></tr>
    <% } %>
    </tbody>
  </table>
</div>

<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.5.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>