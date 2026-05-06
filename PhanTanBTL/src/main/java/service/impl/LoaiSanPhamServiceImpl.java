package service.impl;

import dao.LoaiSanPhamDAO;
import dto.LoaiSanPhamDto;
import entity.LoaiSanPham;
import mapper.Mapper;
import service.LoaiSanPhamService;

import java.util.List;

public class LoaiSanPhamServiceImpl implements LoaiSanPhamService {
    private final LoaiSanPhamDAO loaiSanPhamDAO;

    public LoaiSanPhamServiceImpl() {
        loaiSanPhamDAO = new LoaiSanPhamDAO();
    }

    @Override
    public List<LoaiSanPhamDto> findAll() {
        List<LoaiSanPham> list = loaiSanPhamDAO.findAll();
        return list.stream()
                .map(lsp -> Mapper.map(lsp, LoaiSanPhamDto.class))
                .toList();
    }

    @Override
    public LoaiSanPhamDto findById(String maLoai) {
        LoaiSanPham lsp = loaiSanPhamDAO.findById(maLoai);
        return Mapper.map(lsp, LoaiSanPhamDto.class);
    }
}
