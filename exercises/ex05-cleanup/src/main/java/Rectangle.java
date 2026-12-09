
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
     * Returns the area of this rectangle.
     *
     * @return the rectangle's area
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the scaling factor
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Returns whether this rectangle has a larger area than another.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle has a larger area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
