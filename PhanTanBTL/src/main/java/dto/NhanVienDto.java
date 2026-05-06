package dto;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class NhanVienDto implements Serializable {
    private String maNhanVien;
    private String hoTen;
    private String ngaySinh;
    private String soDienThoai;
    private String diaChi;
    private String chucDanh;
    private String role;
}
