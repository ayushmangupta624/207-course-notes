/**
 * A rectangle with a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the product of the width and the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions of the rectangle by the given factor.
   *
   * @param factor the multiplier applied to the width and the height
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Returns whether this rectangle has a larger area than another rectangle.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle's area is strictly greater than other's
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
