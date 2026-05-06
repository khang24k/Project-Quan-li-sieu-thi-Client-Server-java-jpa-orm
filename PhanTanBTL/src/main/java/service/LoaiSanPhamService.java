package service;

import dto.LoaiSanPhamDto;

import java.util.List;

public interface LoaiSanPhamService {
    List<LoaiSanPhamDto> findAll();
    LoaiSanPhamDto findById(String maLoai);
}
