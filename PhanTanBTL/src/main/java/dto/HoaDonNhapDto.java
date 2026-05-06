package dto;

import lombok.*;
import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class HoaDonNhapDto implements Serializable {
    private String maDonNhap;
    private String ngayLap;
    private double tongTien;
}
