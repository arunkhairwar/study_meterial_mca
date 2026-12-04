import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class LifeServlet extends HttpServlet {
    public void init() throws ServletException {                 // called ONCE
        System.out.println("init(): servlet loaded");
    }
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {               // called for EVERY request
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        String name = req.getParameter("name");
        out.println("<h2>Hello " + name + "</h2>");
    }
    public void destroy() {                                      // called ONCE at unload
        System.out.println("destroy(): servlet removed");
    }
}
