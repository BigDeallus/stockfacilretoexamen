<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="WEB-INF/jsp/comun/encabezado.jsp" %>
<h1 class="h3">Hola, <c:out value="${sessionScope.usuario.nombre}"/></h1>
<p class="mb-4">Elegí un módulo para comenzar.</p>
<div class="row row-cols-1 row-cols-md-2 ${sessionScope.usuario.rol == 'ADMIN' ? 'row-cols-lg-3' : 'row-cols-xl-4'} g-4 mb-5">

    <div class="col">
        <article class="card modulo h-100">
            <i aria-hidden="true"><svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.7" stroke-linejoin="round"><path d="M3 3h7v7H3z M14 3h7v7h-7z M3 14h7v7H3z M14 14h7v7h-7z"/></svg></i>
            <h2 class="h5">Categorías</h2>
            <p>Organizá los productos por tipo.</p>
            <a class="btn btn-primary mt-auto align-self-start" href="categorias">Ir a categorías</a>
        </article>
    </div>

    <div class="col">
        <article class="card modulo h-100">
            <i aria-hidden="true"><svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.7" stroke-linejoin="round"><path d="M2 17V5h12v12H8 M14 9h5l3 5v3h-2 M14 17h2 M8 17a2 2 0 1 1-4 0 2 2 0 1 1 4 0 M20 17a2 2 0 1 1-4 0 2 2 0 1 1 4 0"/></svg></i>
            <h2 class="h5">Proveedores</h2>
            <p>Consultá contactos y datos de proveedores.</p>
            <a class="btn btn-primary mt-auto align-self-start" href="proveedores">Ir a proveedores</a>
        </article>
    </div>

    <div class="col">
        <article class="card modulo h-100">
            <i aria-hidden="true"><svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.7" stroke-linejoin="round"><path d="M3 7l9-5 9 5v10l-9 5-9-5z M3 7l9 5 9-5 M12 12v10 M7.5 4.5l9 5"/></svg></i>
            <h2 class="h5">Productos</h2>
            <p>Buscá artículos, precios y existencias.</p>
            <a class="btn btn-primary mt-auto align-self-start" href="productos">Ir a productos</a>
        </article>
    </div>

    <div class="col">
        <article class="card modulo h-100">
            <i aria-hidden="true"><svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.7" stroke-linejoin="round"><path d="M3 7h18l-4-4 M21 17H3l4 4"/></svg></i>
            <h2 class="h5">Movimientos</h2>
            <p>Registrá entradas y salidas de inventario.</p>
            <a class="btn btn-primary mt-auto align-self-start" href="movimientos">Ir a movimientos</a>
        </article>
    </div>
<c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
    <div class="col">
        <article class="card modulo h-100">
            <i aria-hidden="true"><svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.7" stroke-linejoin="round"><path d="M15 8a4 4 0 1 1-8 0 4 4 0 1 1 8 0 M3 21a8 7 0 0 1 16 0 M20 6v6 M17 9h6"/></svg></i>
            <h2 class="h5">Usuarios</h2>
            <p>Administrá cuentas y permisos de acceso.</p>
            <a class="btn btn-primary mt-auto align-self-start" href="usuarios">Ir a usuarios</a>
        </article>
    </div>

    <div class="col">
        <article class="card modulo h-100">
            <i aria-hidden="true"><svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.7" stroke-linejoin="round"><path d="M3 3v18h18 M8 16v-5 M13 16V5 M18 16V8"/></svg></i>
            <h2 class="h5">Reportes</h2>
            <p>Revisá el stock bajo y exportá informes.</p>
            <a class="btn btn-primary mt-auto align-self-start" href="reportes">Ir a reportes</a>
        </article>
    </div>
</c:if>
</div>
<%@ include file="WEB-INF/jsp/comun/pie.jsp" %>
