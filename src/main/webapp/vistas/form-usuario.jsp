<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Formulario de Usuario</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-4">
        <h1 class="text-center">
            <c:if test="${usuario != null}">Editar Usuario</c:if>
            <c:if test="${usuario == null}">Nuevo Usuario</c:if>
        </h1>

        <!-- Formulario con método POST -->
        <form action="usuarios" method="post" class="card p-4">
            <c:if test="${usuario != null}">
                <input type="hidden" name="id" value="${usuario.id}">
            </c:if>

            <div class="row">
                <div class="col-md-6">
                    <div class="mb-3">
                        <label for="nombre" class="form-label">Nombre:</label>
                        <input type="text" class="form-control" id="nombre" name="nombre" 
                               value="${usuario.nombre}" required>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="mb-3">
                        <label for="apellido" class="form-label">Apellido:</label>
                        <input type="text" class="form-control" id="apellido" name="apellido" 
                               value="${usuario.apellido}" required>
                    </div>
                </div>
            </div>

            <div class="mb-3">
                <label for="email" class="form-label">Email:</label>
                <input type="email" class="form-control" id="email" name="email" 
                       value="${usuario.email}" required>
            </div>

            <div class="mb-3">
                <label for="password" class="form-label">Password:</label>
                <input type="password" class="form-control" id="password" name="password" 
                       value="${usuario.password}" required>
            </div>

            <div class="row">
                <div class="col-md-6">
                    <div class="mb-3">
                        <label for="rol" class="form-label">Rol:</label>
                        <select class="form-control" id="rol" name="rol" required>
                            <option value="">Seleccione un rol</option>
                            <option value="admin" ${usuario.rol == 'admin' ? 'selected' : ''}>Administrador</option>
                            <option value="usuario" ${usuario.rol == 'usuario' ? 'selected' : ''}>Usuario</option>
                            <option value="cliente" ${usuario.rol == 'cliente' ? 'selected' : ''}>Cliente</option>
                        </select>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="mb-3">
                        <label for="estado" class="form-label">Estado:</label>
                        <select class="form-control" id="estado" name="estado" required>
                            <option value="1" ${usuario.estado ? 'selected' : ''}>Activo</option>
                            <option value="0" ${not usuario.estado ? 'selected' : ''}>Inactivo</option>
                        </select>
                    </div>
                </div>
            </div>

            <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                <a href="usuarios" class="btn btn-secondary me-md-2">Cancelar</a>
                <c:if test="${usuario != null}">
                    <button type="submit" class="btn btn-warning" name="action" value="actualizar">Actualizar</button>
                </c:if>
                <c:if test="${usuario == null}">
                    <button type="submit" class="btn btn-success" name="action" value="guardar">Guardar</button>
                </c:if>
            </div>
        </form>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>