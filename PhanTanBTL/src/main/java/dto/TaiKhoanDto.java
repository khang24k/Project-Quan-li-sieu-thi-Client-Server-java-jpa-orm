package dto;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class TaiKhoanDto implements Serializable {
    private String maNhanVien;
    private String matKhau;
}
