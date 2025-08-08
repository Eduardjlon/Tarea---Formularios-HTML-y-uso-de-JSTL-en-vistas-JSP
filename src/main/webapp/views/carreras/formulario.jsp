<%@ page contentType="text/html" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>${carrera != null ? "Editar Carrera" : "Nueva Carrera"}</h2>

<form method="post" action="">
  <input type="hidden" name="accion" value="guardar" />
  <c:if test="${carrera != null}">
    <input type="hidden" name="id" value="${carrera.id}" />
  </c:if>

  <div class="mb-3">
    <label class="form-label">Nombre</label>
    <input type="text" name="nombre" class="form-control" required value="${carrera.nombre != null ? carrera.nombre : ''}" />
  </div>

  <div class="mb-3">
    <label class="form-label">Código</label>
    <input type="text" name="codigo" class="form-control" required value="${carrera.codigo != null ? carrera.codigo : ''}" />
  </div>

  <div class="mb-3">
    <label class="form-label">Facultad</label>
    <input type="text" name="facultad" class="form-control" required value="${carrera.facultad != null ? carrera.facultad : ''}" />
  </div>

  <div class="mb-3">
    <label class="form-label">Nivel</label>
    <input type="text" name="nivel" class="form-control" value="${carrera.nivel != null ? carrera.nivel : ''}" />
  </div>

  <div class="mb-3">
    <label class="form-label">Estado Activa</label>
    <input type="checkbox" name="estadoActiva" <c:if test="${carrera != null && carrera.estadoActiva}">checked</c:if> />
  </div>

  <div class="mb-3">
    <label class="form-label">Descripción</label>
    <textarea name="descripcion" class="form-control">${carrera.descripcion != null ? carrera.descripcion : ''}</textarea>
  </div>

  <button type="submit" class="btn btn-success">Guardar</button>
  <a href="carreras" class="btn btn-secondary">Cancelar</a>
</form>
