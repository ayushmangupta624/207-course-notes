/**
 * A simple rectangle, described by how wide and how tall it is.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Makes a new rectangle with the given width and height.
   *
   * @param width how wide the rectangle is
   * @param height how tall the rectangle is
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Works out how much space this rectangle covers.
   *
   * @return width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Stretches or shrinks the rectangle by multiplying both sides by factor.
   *
   * @param factor how much to multiply each side by
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Checks whether this rectangle is bigger (by area) than another one.
   *
   * @param other the rectangle we're comparing against
   * @return true if this one has more area, false if it's the same size or smaller
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
