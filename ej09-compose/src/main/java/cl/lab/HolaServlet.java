package cl.lab;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/hola")
public class HolaServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    String ambiente = System.getenv().getOrDefault("AMBIENTE", "sin definir");
    resp.setContentType("text/html; charset=UTF-8");
    resp.getWriter().println("<h1>Hola desde Java</h1><p>Ambiente: " + ambiente + "</p>");
  }
}