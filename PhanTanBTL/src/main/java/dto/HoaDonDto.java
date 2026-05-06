package dto;

import lombok.*;
import java.io.Serializable;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class HoaDonDto implements Serializable {
    private String maHoaDon;
    private String ngayLap;
    private double tongTien;
    private String phuongThuc;
    private String maNhanVien;
    private List<ChiTietHoaDonDto> chiTietHoaDons;
}
