/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {

  private double width;
  private double height;

  /**
     * Constructs a Rectangle.
     *
     * @param w the width
     * @param h the height
     */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
     * Calculates the area of this rectangle.
     *
     * @return the area
     */
  public double area() {
    return width * height;
  }

  /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the scale factor
     */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
     * Determines whether this rectangle has a larger area than another.
     *
     * @param other the rectangle to compare against
     * @return true if this rectangle has a larger area; false otherwise
     */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
