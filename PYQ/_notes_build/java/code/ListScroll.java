import javax.swing.*;
public class ListScroll {
    public static void main(String[] args) {
        String[] langs = {"Java", "PHP", "Python", "C", "C++", "SQL", "JavaScript", "Kotlin"};
        JList<String> list = new JList<>(langs);
        JScrollPane sp = new JScrollPane(list);   // list added to scroll pane
        JFrame f = new JFrame("List in ScrollPane");
        f.add(sp);
        f.setSize(200, 120);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
