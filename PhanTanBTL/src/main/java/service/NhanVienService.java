package service;

import dto.NhanVienDto;

import java.util.List;

public interface NhanVienService {
    NhanVienDto findByUsernameAndPassword(String username, String password);
    List<NhanVienDto> findAll();
    NhanVienDto findById(String maNhanVien);
    void save(NhanVienDto nhanVienDto, String matKhau);
    void update(NhanVienDto nhanVienDto);
    void delete(String maNhanVien);
    void changePassword(String maNhanVien, String newPassword);
}
