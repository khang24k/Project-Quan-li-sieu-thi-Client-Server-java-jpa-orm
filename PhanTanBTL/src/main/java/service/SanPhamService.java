package service;

import dto.SanPhamDto;

import java.util.List;

public interface SanPhamService {
    List<SanPhamDto> findAll();
    SanPhamDto findById(String maSanPham);
    void save(SanPhamDto sanPhamDto);
    void update(SanPhamDto sanPhamDto);
    void delete(String maSanPham);
}
