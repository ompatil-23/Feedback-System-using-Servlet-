import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/auth")
public class Auth extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int rating = Integer.parseInt(req.getParameter("rating"));
        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");
        out.print("<h1>Authentication page</h1>");
        if (rating == 5 ){
            RequestDispatcher dis = req.getRequestDispatcher("/5");
            dis.forward(req,resp);
       } else if (rating == 4){
            RequestDispatcher dis = req.getRequestDispatcher("/4");
            dis.forward(req, resp);
        } else if (rating <= 3) {
            RequestDispatcher dis = req.getRequestDispatcher("/3");
            dis.forward(req, resp);
        } else {
            RequestDispatcher dis = req.getRequestDispatcher("invalid-rating");
            dis.forward(req, resp);
        }
    }
}
