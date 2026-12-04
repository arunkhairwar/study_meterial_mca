import java.applet.Applet;
import java.awt.Graphics;
/* <applet code="ParamApplet.class" width="300" height="100">
     <param name="user"  value="Rahul">
     <param name="course" value="MCA">
   </applet> */
public class ParamApplet extends Applet {
    String user, course;
    public void init() {
        user   = getParameter("user");      // read <param> value
        course = getParameter("course");
        if (user == null) user = "Guest";
    }
    public void paint(Graphics g) {
        g.drawString("Hello " + user + ", Course: " + course, 20, 50);
    }
}
