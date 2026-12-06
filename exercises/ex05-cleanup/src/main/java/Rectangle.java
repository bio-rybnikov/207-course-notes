/** A rectangle. */
public class Rectangle {

  /** The width of this rectangle. */
  private double width;

  /** The height of this rectangle. */
  private double height;

  /** Creates a new rectangle with given width and height. */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /** Calculates and returns the area of this rectangle. */
  public double area() {
    return width * height;
  }

  /** Scales this rectangle by the factor. */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /** Returns which rectangle is larger. */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
