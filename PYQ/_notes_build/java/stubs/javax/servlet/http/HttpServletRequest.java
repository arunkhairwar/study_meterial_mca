package javax.servlet.http; public interface HttpServletRequest { String getParameter(String n); Cookie[] getCookies(); HttpSession getSession(); }
