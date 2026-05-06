package dto;

import lombok.*;
import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ChiTietHoaDonDto implements Serializable {
    private String maHoaDon;
    private SanPhamDto sanPham;
    private int soLuong;
    private double donGia;
    private double thanhTien;
}
