package dto;

import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class NhaCungCapDto implements Serializable {
    private String maNhaCungCap;
    private String tenNhaCungCap;
    private String diaChi;
}
