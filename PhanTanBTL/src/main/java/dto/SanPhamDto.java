package dto;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class SanPhamDto implements Serializable {
    private String maSanPham;
    private String tenSanPham;
    private String maLoaiSanPham;
    private String tenLoaiSanPham;
    private String maNhaCungCap;
    private String tenNhaCungCap;
    private Double gia;
    private Integer soLuong;
}
