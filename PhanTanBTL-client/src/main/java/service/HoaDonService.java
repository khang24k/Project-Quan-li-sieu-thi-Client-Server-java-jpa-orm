package service;

import dto.HoaDonDto;

import java.util.List;

public interface HoaDonService {
    void save(HoaDonDto dto) throws Exception;
    List<HoaDonDto> findAll();
}
