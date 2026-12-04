import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class CookieSessionServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        // ---- COOKIE: stored in the browser ----
        Cookie c = new Cookie("user", "Rahul");
        c.setMaxAge(60 * 60);                       // 1 hour
        res.addCookie(c);                           // send to browser
        Cookie[] all = req.getCookies();            // read cookies sent back
        if (all != null)
            for (Cookie k : all) out.println(k.getName() + " = " + k.getValue() + "<br>");

        // ---- SESSION: stored on the server ----
        HttpSession session = req.getSession();     // create or get session
        Integer visits = (Integer) session.getAttribute("visits");
        visits = (visits == null) ? 1 : visits + 1;
        session.setAttribute("visits", visits);     // session variable
        out.println("Visits in this session: " + visits);
    }
}
