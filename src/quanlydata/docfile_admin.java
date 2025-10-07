
package quanlydata;

import cacdulieu.NguoiDung;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class docfile_admin {
      private static final String FILE_PATH = "data/nguoidung.txt";

    /**
     * Đọc file nguoidung.txt và trả về danh sách các đối tượng NguoiDung.
     * @return List<NguoiDung>
     */
    public List<NguoiDung> layDanhSach() {
        List<NguoiDung> danhSachNguoiDung = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));

            // Bỏ qua dòng tiêu đề
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                String[] data = line.split(",");

                if (data.length == 7) {
                    // Tạo đối tượng NguoiDung từ dữ liệu đọc được
                    NguoiDung user = new NguoiDung(
                        data[2], // hoten
                        data[3], // DiaChi
                        data[4], // SDT
                        data[5], // email
                        data[0], // username
                        data[1], // password
                        data[6]  // chucvu
                    );
                    danhSachNguoiDung.add(user);
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi đọc file người dùng: " + e.getMessage());
        }
        return danhSachNguoiDung;
    }
}
    
