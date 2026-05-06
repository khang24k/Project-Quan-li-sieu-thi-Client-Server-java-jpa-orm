package mapper;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import dto.NhanVienDto;
import dto.SanPhamDto;
import entity.NhanVien;
import entity.SanPham;

public class Mapper {

    private static final ObjectMapper MAPPER;

    static {
        MAPPER = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    /**
     * Generic map: chuyển đổi bất kỳ source nào sang target class
     * sử dụng Jackson ObjectMapper.convertValue
     */
    public static <S, T> T map(S source, Class<T> target) {
        if (source == null)
            return null;
        return MAPPER.convertValue(source, target);
    }

    /**
     * Custom map: SanPham -> SanPhamDto
     * Flatten các quan hệ ManyToOne (LoaiSanPham, NhaCungCap) thành các trường String
     */
    public static SanPhamDto map(SanPham sanPham) {
        if (sanPham == null) return null;

        SanPhamDto dto = SanPhamDto.builder()
                .maSanPham(sanPham.getMaSanPham())
                .tenSanPham(sanPham.getTenSanPham())
                .gia(sanPham.getGia())
                .soLuong(sanPham.getSoLuong())
                .build();

        if (sanPham.getLoaiSanPham() != null) {
            dto.setMaLoaiSanPham(sanPham.getLoaiSanPham().getMaLoai());
            dto.setTenLoaiSanPham(sanPham.getLoaiSanPham().getTenLoai());
        }

        if (sanPham.getNhaCungCap() != null) {
            dto.setMaNhaCungCap(sanPham.getNhaCungCap().getMaNhaCungCap());
            dto.setTenNhaCungCap(sanPham.getNhaCungCap().getTenNhaCungCap());
        }

        return dto;
    }

    /**
     * Custom map: NhanVien -> NhanVienDto
     * Loại bỏ các quan hệ OneToMany/OneToOne (taiKhoan, hoaDons, hoaDonNhaps)
     */
    public static NhanVienDto map(NhanVien nhanVien) {
        if (nhanVien == null) return null;

        return NhanVienDto.builder()
                .maNhanVien(nhanVien.getMaNhanVien())
                .hoTen(nhanVien.getHoTen())
                .ngaySinh(nhanVien.getNgaySinh())
                .soDienThoai(nhanVien.getSoDienThoai())
                .diaChi(nhanVien.getDiaChi())
                .chucDanh(nhanVien.getChucDanh())
                .role(nhanVien.getRole())
                .build();
    }

    /**
     * Custom map: NhaCungCap -> NhaCungCapDto to avoid Jackson LazyInitializationException
     */
    public static dto.NhaCungCapDto map(entity.NhaCungCap ncc, Class<dto.NhaCungCapDto> target) {
        if (ncc == null) return null;
        return dto.NhaCungCapDto.builder()
                .maNhaCungCap(ncc.getMaNhaCungCap())
                .tenNhaCungCap(ncc.getTenNhaCungCap())
                .diaChi(ncc.getDiaChi())
                .build();
    }

    /**
     * Custom map: LoaiSanPham -> LoaiSanPhamDto to avoid Jackson LazyInitializationException
     */
    public static dto.LoaiSanPhamDto map(entity.LoaiSanPham lsp, Class<dto.LoaiSanPhamDto> target) {
        if (lsp == null) return null;
        return dto.LoaiSanPhamDto.builder()
                .maLoai(lsp.getMaLoai())
                .tenLoai(lsp.getTenLoai())
                .build();
    }
}
