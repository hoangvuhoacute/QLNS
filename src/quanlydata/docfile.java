package quanlydata; // Giả sử bạn tạo package dal

import cacdulieu.Sach; // Import lớp Sach từ package của bạn
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class docfile {

    // Đường dẫn tới file dữ liệu. Hãy đảm bảo bạn đã tạo thư mục "data"
    // và file "sach.txt" bên trong đó.
    private static final String FILE_PATH = "data/sach.txt";

    /**
     * Hàm này đọc file sach.txt và chuyển đổi nội dung thành một danh sách các đối tượng Sach.
     * Đây là hàm duy nhất mà lớp Giao diện (thông qua BLL) cần gọi để lấy dữ liệu.
     *
     * @return Một danh sách (List) chứa các đối tượng Sach. Trả về danh sách rỗng nếu file không có dữ liệu hoặc có lỗi.
     */
    public List<Sach> layDanhSach() {
        List<Sach> danhSachSach = new ArrayList<>();

        try {
            // BƯỚC 1: Đọc tất cả các dòng từ file.
            // Kết quả là một List<String>, ví dụ: ["MaSach,TenSach,...", "S001,Đắc Nhân Tâm,..."]
            List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));

            // BƯỚC 2: Bắt đầu lặp từ dòng thứ 2 (chỉ số 1) để bỏ qua dòng tiêu đề.
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i); // Lấy ra dòng hiện tại, ví dụ: "S001,Đắc Nhân Tâm,..."

                // BƯỚC 3: "Phiên dịch" dòng hiện tại
                String[] data = line.split(","); // Tách chuỗi bằng dấu phẩy

                // Kiểm tra xem dòng có đủ 7 cột dữ liệu không để tránh lỗi
                if (data.length == 7) {
                    // Tạo đối tượng Sach từ mảng data vừa tách được
                    // Chú ý việc chuyển đổi kiểu dữ liệu từ String sang int và BigDecimal
                    Sach sach = new Sach(
                        data[0], // maSach
                        data[1], // tenSach
                        data[2], // tacGia
                        data[3], // nhaXuatBan
                        Integer.parseInt(data[4].trim()), // soLuong (trim() để xóa khoảng trắng)
                        new BigDecimal(data[5].trim()),   // donGia
                        data[6]  // maTheLoai
                    );

                    // Thêm đối tượng Sach vừa tạo vào danh sách kết quả
                    danhSachSach.add(sach);
                }
            }
        } catch (IOException e) {
            // Nếu có lỗi khi đọc file (ví dụ: file không tồn tại), in lỗi ra console
            System.out.println("Lỗi khi đọc file sach.txt: " + e.getMessage());
        } catch (NumberFormatException e) {
            // Nếu có lỗi khi chuyển đổi chuỗi thành số (ví dụ: "abc" không thể thành số lượng)
            System.out.println("Lỗi định dạng dữ liệu số trong file sach.txt: " + e.getMessage());
        }

        // Trả về danh sách các đối tượng Sach đã được "phiên dịch"
        return danhSachSach;
    }
}