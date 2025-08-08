package com.darwinruiz.edujspapp.controllers;

import com.darwinruiz.edujspapp.models.Carrera;
import com.darwinruiz.edujspapp.services.CarreraService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/carreras")
public class CarreraControlador extends HttpServlet {
    private final CarreraService service = new CarreraService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "nuevo" -> {
                request.setAttribute("vista", "/views/carreras/formulario.jsp");
                request.getRequestDispatcher("/plantilla.jsp").forward(request, response);
            }
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                Carrera carrera = service.buscarPorId(id);
                request.setAttribute("carrera", carrera);
                request.setAttribute("vista", "/views/carreras/formulario.jsp");
                request.getRequestDispatcher("/plantilla.jsp").forward(request, response);
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                service.eliminar(id);
                response.sendRedirect("carreras?accion=listar");
            }
            default -> {
                List<Carrera> lista = service.obtenerTodos();
                request.setAttribute("carreras", lista);
                request.setAttribute("vista", "/views/carreras/lista_carreras.jsp");
                request.getRequestDispatcher("/plantilla.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idTexto = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String codigo = request.getParameter("codigo");
        String facultad = request.getParameter("facultad");
        String nivel = request.getParameter("nivel");
        String[] modalidadesArray = request.getParameterValues("modalidades");
        List<String> modalidades = modalidadesArray != null ? List.of(modalidadesArray) : List.of();
        boolean estadoActiva = request.getParameter("estadoActiva") != null;
        String descripcion = request.getParameter("descripcion");

        Carrera carrera = new Carrera(
                idTexto != null && !idTexto.isBlank() ? Integer.parseInt(idTexto) : 0,
                nombre,
                codigo,
                facultad,
                nivel,
                modalidades,
                estadoActiva,
                descripcion
        );

        if (idTexto == null || idTexto.isBlank()) {
            service.registrar(carrera);
        } else {
            service.actualizar(carrera);
        }

        response.sendRedirect("carreras?accion=listar");
    }
}
