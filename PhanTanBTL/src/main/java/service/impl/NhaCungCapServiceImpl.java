package service.impl;

import dao.NhaCungCapDAO;
import dto.NhaCungCapDto;
import entity.NhaCungCap;
import mapper.Mapper;
import service.NhaCungCapService;

import java.util.List;

public class NhaCungCapServiceImpl implements NhaCungCapService {
    private final NhaCungCapDAO nhaCungCapDAO;

    public NhaCungCapServiceImpl() {
        nhaCungCapDAO = new NhaCungCapDAO();
    }

    @Override
    public List<NhaCungCapDto> findAll() {
        List<NhaCungCap> list = nhaCungCapDAO.findAll();
        return list.stream()
                .map(ncc -> Mapper.map(ncc, NhaCungCapDto.class))
                .toList();
    }

    @Override
    public NhaCungCapDto findById(String maNhaCungCap) {
        NhaCungCap ncc = nhaCungCapDAO.findById(maNhaCungCap);
        return Mapper.map(ncc, NhaCungCapDto.class);
    }
}
