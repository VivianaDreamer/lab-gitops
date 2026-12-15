package cl.lab;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/visitas")
public class VisitasServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    resp.setContentType("text/html; charset=UTF-8");
    String url = "jdbc:postgresql://" + System.getenv("DB_HOST") + ":5432/" + System.getenv("DB_NAME");

    try {
      Class.forName("org.postgresql.Driver");
      try (Connection con = DriverManager.getConnection(url, System.getenv("DB_USER"), System.getenv("DB_PASSWORD"))) {
        try (PreparedStatement ins = con.prepareStatement("INSERT INTO visita (navegador) VALUES (?)")) {
          ins.setString(1, req.getHeader("User-Agent"));
          ins.executeUpdate();
        }
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT count(*) FROM visita")) {
          rs.next();
          resp.getWriter().println("<h1>Visitas registradas: " + rs.getLong(1) + "</h1>");
        }
      }
    } catch (Exception e) {
      resp.setStatus(500);
      resp.getWriter().println("<h1>Error con la base de datos</h1><pre>" + e.getMessage() + "</pre>");
    }
  }
}