import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/home")
public class Home extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        out.print("<html>");
            out.print("<head>");
                out.print("<title>Feedback Form</title>");
            out.print("<head>");
            out.print("<body>");
                out.print("<center>");
                        out.print("<h1>Feedback Form</h1>");
                        out.print("<form action = 'auth'>");
                        out.print("Enter ur name : <input type = 'text' name = 'name'>");
                        out.print("</br></br>");
                        out.print("Enter ur yr : <input type = 'text' name = 'year'>");
                        out.print("</br></br>");
                        out.print("Rate out of 5 : <input type = 'number' name = 'rating'>");
                        out.print("</br></br>");
                        out.print("<button type = 'submit'>Submit</button>");
                    out.print("</form>");
                out.print("</center>");
            out.print("</body>");
        out.print("</html>");
    }
}
