package service.impl;

import dto.SanPhamDto;
import network.CommandType;
import network.Request;
import network.Response;
import network.SocketManager;
import service.SanPhamService;

import java.util.ArrayList;
import java.util.List;

public class SanPhamServiceImpl implements SanPhamService {
    @Override
    public List<SanPhamDto> findAll() {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.SANPHAM_LOAD_ALL)
                    .build();
            Response res = SocketManager.getInstance().sendRequest(req);
            if (res.getStatus() == 200) {
                return (List<SanPhamDto>) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    @Override
    public SanPhamDto findById(String maSanPham) {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.SANPHAM_FIND_BY_ID)
                    .data(maSanPham)
                    .build();
            Response res = SocketManager.getInstance().sendRequest(req);
            if (res.getStatus() == 200) {
                return (SanPhamDto) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void save(SanPhamDto dto) {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.SANPHAM_SAVE)
                    .data(dto)
                    .build();
            SocketManager.getInstance().sendRequest(req);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(SanPhamDto dto) {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.SANPHAM_UPDATE)
                    .data(dto)
                    .build();
            SocketManager.getInstance().sendRequest(req);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String maSanPham) {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.SANPHAM_DELETE)
                    .data(maSanPham)
                    .build();
            SocketManager.getInstance().sendRequest(req);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
