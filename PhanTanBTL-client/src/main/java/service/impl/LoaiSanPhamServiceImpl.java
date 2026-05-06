package service.impl;

import dto.LoaiSanPhamDto;
import network.CommandType;
import network.Request;
import network.Response;
import network.SocketManager;
import service.LoaiSanPhamService;

import java.util.ArrayList;
import java.util.List;

public class LoaiSanPhamServiceImpl implements LoaiSanPhamService {
    @Override
    public List<LoaiSanPhamDto> findAll() {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.LOAISANPHAM_LOAD_ALL)
                    .build();
            Response res = SocketManager.getInstance().sendRequest(req);
            if (res.getStatus() == 200) {
                return (List<LoaiSanPhamDto>) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    @Override
    public LoaiSanPhamDto findById(String maLoai) {
        return null;
    }


}
