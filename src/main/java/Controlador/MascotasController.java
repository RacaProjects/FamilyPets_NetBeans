/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controlador;

import Modelo.MascotasDao;
import Modelo.Mascotas;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MascotasController")
public class MascotasController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "verMascotas"; // Por defecto
        }

        MascotasDao dao = new MascotasDao();

        switch (accion) {
            case "verMascotas":
                List<Mascotas> lista = dao.listar();
                request.setAttribute("mascotas", lista);
                request.getRequestDispatcher("Vista/Mascotas/lista.jsp").forward(request, response);
                break;

            case "nuevaMascota":
                request.getRequestDispatcher("Vista/Mascotas/nueva.jsp").forward(request, response);
                break;

            case "guardarMascota":
                String nombre = request.getParameter("nombre");
                int edad = Integer.parseInt(request.getParameter("edad"));
                String genero = request.getParameter("genero");

                Mascotas mascota = new Mascotas();
                mascota.setNombre(nombre);
                mascota.setEdad(edad);
                mascota.setGenero(genero);

                dao.guardar(mascota);
                response.sendRedirect("MascotasController?accion=verMascotas");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response); // Manda los POST a GET
    }
}
