package iuh.fit.se;

/**
 * Lớp Rectangle đại diện cho một hình chữ nhật
 * với chiều dài và chiều rộng.
 * Cung cấp các phương thức để lấy diện tích, chu vi,
 * và thay đổi kích thước.
 */
public class Rectangle {
    private double length;
    private double width;

    /**
     * Constructor mặc định, tạo hình chữ nhật có chiều dài và chiều rộng bằng 1.
     */
    public Rectangle() {
        this.length = 1;
        this.width = 1;
    }

    /**
     * Constructor tạo hình chữ nhật với chiều dài và chiều rộng cho trước.
     * 
     * @param length Chiều dài hình chữ nhật, phải lớn hơn 0.
     * @param width Chiều rộng hình chữ nhật, phải lớn hơn 0.
     * @throws IllegalArgumentException Nếu length hoặc width nhỏ hơn 0.
     */
    public Rectangle(double length, double width) {
        if (length < 0 || width < 0) {
            throw new IllegalArgumentException("Length and width must be greater than 0");
        }
        this.length = length;
        this.width = width;
    }

    /**
     * Lấy chiều dài của hình chữ nhật.
     * @return Chiều dài
     */
    public double getLength() {
        return length;
    }

    /**
     * Lấy chiều rộng của hình chữ nhật.
     * @return Chiều rộng
     */
    public double getWidth() {
        return width;
    }

    /**
     * Đặt chiều dài mới cho hình chữ nhật.
     * @param newVal Giá trị chiều dài mới, phải lớn hơn 0.
     * @throws IllegalArgumentException Nếu newVal nhỏ hơn 0.
     */
    public void setLength(double newVal) {
        if (newVal < 0) {
            throw new IllegalArgumentException("Length must be greater than 0");
        }
        this.length = newVal;
    }

    /**
     * Đặt chiều rộng mới cho hình chữ nhật.
     * @param newVal Giá trị chiều rộng mới, phải lớn hơn 0.
     * @throws IllegalArgumentException Nếu newVal nhỏ hơn 0.
     */
    public void setWidth(double newVal) {
        if (newVal < 0) {
            throw new IllegalArgumentException("Width must be greater than 0");
        }
        this.width = newVal;
    }

    /**
     * Tính diện tích hình chữ nhật.
     * @return Diện tích = length * width
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Tính chu vi hình chữ nhật.
     * @return Chu vi = 2 * (length + width)
     */
    public double getPerimeter() {
        return 2 * (length + width);
    }

    /**
     * Trả về chuỗi mô tả đối tượng hình chữ nhật.
     * @return Chuỗi mô tả
     */
    @Override
    public String toString() {
        return "Rectangle[length=" + length + ", width=" + width + 
               ", perimeter=" + getPerimeter() + 
               ", area=" + getArea() + "]";
    }
}
