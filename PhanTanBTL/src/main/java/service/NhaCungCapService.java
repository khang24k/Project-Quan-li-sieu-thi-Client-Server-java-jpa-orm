package service;

import dto.NhaCungCapDto;

import java.util.List;

public interface NhaCungCapService {
    List<NhaCungCapDto> findAll();
    NhaCungCapDto findById(String maNhaCungCap);
}
