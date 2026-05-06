package service.impl;

import dao.NhanVienDAO;
import dto.NhanVienDto;
import entity.NhanVien;
import entity.TaiKhoan;
import mapper.Mapper;
import service.NhanVienService;

import java.util.List;

public class NhanVienServiceImpl implements NhanVienService {
    private final NhanVienDAO nhanVienDAO;

    public NhanVienServiceImpl() {
        nhanVienDAO = new NhanVienDAO();
    }

    @Override
    public NhanVienDto findByUsernameAndPassword(String username, String password) {
        NhanVien nv = nhanVienDAO.findByUsernameAndPassword(username, password);
        return Mapper.map(nv);
    }

    @Override
    public List<NhanVienDto> findAll() {
        List<NhanVien> list = nhanVienDAO.findAll();
        return list.stream()
                .map(Mapper::map)
                .toList();
    }

    @Override
    public NhanVienDto findById(String maNhanVien) {
        NhanVien nv = nhanVienDAO.findById(maNhanVien);
        return Mapper.map(nv);
    }

    @Override
    public void save(NhanVienDto dto, String matKhau) {
        NhanVien nv = NhanVien.builder()
                .maNhanVien(dto.getMaNhanVien())
                .hoTen(dto.getHoTen())
                .ngaySinh(dto.getNgaySinh())
                .soDienThoai(dto.getSoDienThoai())
                .diaChi(dto.getDiaChi())
                .chucDanh(dto.getChucDanh())
                .role(dto.getRole())
                .build();
        nv.setTaiKhoan(TaiKhoan.builder().nhanVien(nv).matKhau(matKhau).build());
        nhanVienDAO.save(nv);
    }

    @Override
    public void update(NhanVienDto dto) {
        NhanVien nv = nhanVienDAO.findById(dto.getMaNhanVien());
        if (nv == null) return;

        nv.setHoTen(dto.getHoTen());
        nv.setNgaySinh(dto.getNgaySinh());
        nv.setSoDienThoai(dto.getSoDienThoai());
        nv.setDiaChi(dto.getDiaChi());
        nv.setChucDanh(dto.getChucDanh());
        nv.setRole(dto.getRole());
        nhanVienDAO.update(nv);
    }

    @Override
    public void delete(String maNhanVien) {
        NhanVien nv = nhanVienDAO.findById(maNhanVien);
        if (nv != null) {
            nhanVienDAO.delete(nv);
        }
    }

    @Override
    public void changePassword(String maNhanVien, String newPassword) {
        NhanVien nv = nhanVienDAO.findById(maNhanVien);
        if (nv != null && nv.getTaiKhoan() != null) {
            nv.getTaiKhoan().setMatKhau(newPassword);
            nhanVienDAO.update(nv);
        }
    }
}
