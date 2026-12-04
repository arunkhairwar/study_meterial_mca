public class Box {
    double l, b, h;
    Box()                          { l = b = h = 1; }          // default
    Box(double s)                  { l = b = h = s; }          // one arg
    Box(double l, double b, double h) {                        // three args
        this.l = l; this.b = b; this.h = h;
    }
    double volume() { return l * b * h; }

    public static void main(String[] args) {
        System.out.println("Box()        = " + new Box().volume());
        System.out.println("Box(3)       = " + new Box(3).volume());
        System.out.println("Box(2,3,4)   = " + new Box(2, 3, 4).volume());
    }
}
