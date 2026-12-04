import java.awt.*;
public class GridDemo extends Frame {
    GridDemo() {
        setLayout(new GridLayout(2, 3));          // 2 rows, 3 columns
        for (int i = 1; i <= 6; i++) add(new Button("Button " + i));
        setTitle("GridLayout Demo");
        setSize(300, 150);
        setVisible(true);
    }
    public static void main(String[] args) { new GridDemo(); }
}
