/** Example 5 cleanup.

 */
public class Rectangle {
  private double width;
  private double height;
  /** Rectangle code.
   *
   * @param w   width
   * @param h   height
   */

  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /** Returns area of rectangle.
   *
   * @return area of rectangle
   */
  public double area() {
    return width * height;
  }

  /**scales the rectangle.
   *
   * @param factor    factor to scale
   *
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /** compares rectangles.
   *
   * @param other   other rectangle
   *
   * @return    if this is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
