/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controlador;

import Modelo.FundacionDao;
import Modelo.Fundacion;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/FundacionController")
public class FundacionController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "verFundaciones";
        }

        FundacionDao dao = new FundacionDao();

        switch (accion) {
            case "verFundaciones":
                List<Fundacion> lista = dao.listar();
                request.setAttribute("fundaciones", lista);
                request.getRequestDispatcher("Vista/Fundacion/lista.jsp").forward(request, response);
                break;

            case "nuevaFundacion":
                request.getRequestDispatcher("Vista/Fundacion/nueva.jsp").forward(request, response);
                break;

            case "guardarFundacion":
                String nombre = request.getParameter("nombre");
                String direccion = request.getParameter("direccion");
                String rut = request.getParameter("rut");

                Fundacion f = new Fundacion();
                f.setNombre(nombre);
                f.setDireccion(direccion);
                f.setRut(rut);

                dao.guardar(f);
                response.sendRedirect("FundacionController?accion=verFundaciones");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
