/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param w the width
     * @param h the height
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Returns the rectangle's area.
     *
     * @return the width multiplied by the height
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales both dimensions by the given factor.
     *
     * @param factor the multiplier applied to width and height
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Reports whether this rectangle has a greater area than another.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle's area is greater
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}