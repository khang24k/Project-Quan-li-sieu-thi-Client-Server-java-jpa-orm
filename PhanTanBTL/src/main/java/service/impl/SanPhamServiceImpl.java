package service.impl;

import dao.LoaiSanPhamDAO;
import dao.NhaCungCapDAO;
import dao.SanPhamDAO;
import dto.SanPhamDto;
import entity.LoaiSanPham;
import entity.NhaCungCap;
import entity.SanPham;
import mapper.Mapper;
import service.SanPhamService;

import java.util.List;

public class SanPhamServiceImpl implements SanPhamService {
    private final SanPhamDAO sanPhamDAO;
    private final LoaiSanPhamDAO loaiSanPhamDAO;
    private final NhaCungCapDAO nhaCungCapDAO;

    public SanPhamServiceImpl() {
        sanPhamDAO = new SanPhamDAO();
        loaiSanPhamDAO = new LoaiSanPhamDAO();
        nhaCungCapDAO = new NhaCungCapDAO();
    }

    @Override
    public List<SanPhamDto> findAll() {
        List<SanPham> list = sanPhamDAO.findAll();
        return list.stream()
                .map(Mapper::map)
                .toList();
    }

    @Override
    public SanPhamDto findById(String maSanPham) {
        SanPham sp = sanPhamDAO.findById(maSanPham);
        return Mapper.map(sp);
    }

    @Override
    public void save(SanPhamDto dto) {
        SanPham sp = SanPham.builder()
                .maSanPham(dto.getMaSanPham())
                .tenSanPham(dto.getTenSanPham())
                .gia(dto.getGia())
                .soLuong(dto.getSoLuong())
                .build();

        if (dto.getMaNhaCungCap() != null) {
            NhaCungCap ncc = nhaCungCapDAO.findById(dto.getMaNhaCungCap());
            sp.setNhaCungCap(ncc);
        }
        if (dto.getMaLoaiSanPham() != null) {
            LoaiSanPham lsp = loaiSanPhamDAO.findById(dto.getMaLoaiSanPham());
            sp.setLoaiSanPham(lsp);
        }

        sanPhamDAO.save(sp);
    }

    @Override
    public void update(SanPhamDto dto) {
        SanPham sp = sanPhamDAO.findById(dto.getMaSanPham());
        if (sp == null) return;

        sp.setTenSanPham(dto.getTenSanPham());
        sp.setGia(dto.getGia());
        sp.setSoLuong(dto.getSoLuong());

        if (dto.getMaNhaCungCap() != null) {
            NhaCungCap ncc = nhaCungCapDAO.findById(dto.getMaNhaCungCap());
            sp.setNhaCungCap(ncc);
        }
        if (dto.getMaLoaiSanPham() != null) {
            LoaiSanPham lsp = loaiSanPhamDAO.findById(dto.getMaLoaiSanPham());
            sp.setLoaiSanPham(lsp);
        }

        sanPhamDAO.update(sp);
    }

    @Override
    public void delete(String maSanPham) {
        sanPhamDAO.deleteSanPham(maSanPham);
    }
}
