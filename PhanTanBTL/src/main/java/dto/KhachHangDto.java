package dto;

import lombok.*;
import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class KhachHangDto implements Serializable {
    private String maKhachHang;
    private String tenKhachHang;
    private String soDienThoai;
    private String diaChi;
}
