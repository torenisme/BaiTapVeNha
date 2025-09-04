package iuh.fit.se;

import java.util.Scanner;

/**
 * Lớp kiểm thử lớp {@link Rectangle}.
 * Cho phép người dùng nhập chiều dài và chiều rộng để tạo hình chữ nhật,
 * sau đó in ra chu vi, diện tích và mô tả hình.
 */
public class TestRectangle {

    /**
     * Constructor mặc định.
     */
    public TestRectangle() {
        // Constructor mặc định, có thể để trống
    }

    /**
     * Phương thức chính khởi chạy chương trình.
     * 
     * @param args Đối số dòng lệnh (không sử dụng).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Nhập chiều dài
            System.out.print("Enter length: ");
            double length = sc.nextDouble();

            // Nhập chiều rộng
            System.out.print("Enter width: ");
            double width = sc.nextDouble();

            // Tạo đối tượng Rectangle
            Rectangle rect = new Rectangle(length, width);

            // In kết quả
            System.out.println("Perimeter: " + rect.getPerimeter());
            System.out.println("Area: " + rect.getArea());
            System.out.println("ToString: " + rect.toString());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
