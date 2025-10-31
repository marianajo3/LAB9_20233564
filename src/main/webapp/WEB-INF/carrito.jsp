<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.example.prueba9.DTOs.CarritoItemDTO"%>
<%@page import="java.math.BigDecimal"%>

<%-- Inclusión de la Navbar --%>
<jsp:include page="/WEB-INF/_navbar.jsp" />

<!DOCTYPE html>
<html>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  <title>Carrito de Compras</title>
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
  <h1>Tu Carrito de Compras</h1>

  <table class="table table-bordered table-striped">
    <thead class="thead-dark">
    <tr>
      <th>ID Item</th>
      <th>ID Producto</th>
      <th>Producto</th>
      <th>Precio Unitario</th>
      <th>Cantidad</th>
      <th>Subtotal (P*C)</th>
    </tr>
    </thead>
    <tbody>
    <%
      List<CarritoItemDTO> listaCarrito = (List<CarritoItemDTO>) request.getAttribute("listaCarrito");
      BigDecimal totalGlobal = BigDecimal.ZERO;

      if (listaCarrito != null && !listaCarrito.isEmpty()) {
        for (CarritoItemDTO item : listaCarrito) {
          totalGlobal = totalGlobal.add(item.getSubtotal()); // Acumular el total
    %>
    <tr>
      <td><%= item.getIdItem() %></td>
      <td><%= item.getIdProducto() %></td>
      <td><%= item.getNombreProducto() %></td>
      <td>S/. <%= item.getPrecioUnit() %></td>
      <td><%= item.getCantidad() %></td>
      <%-- Subtotal calculado (Req. 3) --%>
      <td>S/. **<%= item.getSubtotal() %>**</td>
    </tr>
    <%      }
    } else { %>
    <tr><td colspan="6" class="text-center">El carrito está vacío.</td></tr>
    <% } %>
    </tbody>
    <tfoot>
    <tr>
      <th colspan="5" class="text-right">Total Global:</th>
      <th>S/. <%= totalGlobal %></th>
    </tr>
    </tfoot>
  </table>

  <% if (totalGlobal.compareTo(BigDecimal.ZERO) > 0) { %>
  <div class="text-right">
    <button class="btn btn-success btn-lg">Proceder al Pago</button>
  </div>
  <% } %>

</div>
</body>
</html>