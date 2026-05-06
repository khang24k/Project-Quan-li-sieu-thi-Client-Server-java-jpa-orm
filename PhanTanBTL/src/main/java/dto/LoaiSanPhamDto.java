package dto;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class LoaiSanPhamDto implements Serializable {
    private String maLoai;
    private String tenLoai;
}
