package service.impl;

import dto.HoaDonNhapDto;
import network.CommandType;
import network.Request;
import network.Response;
import network.SocketManager;
import service.HoaDonNhapService;

import java.util.ArrayList;
import java.util.List;

public class HoaDonNhapServiceImpl implements HoaDonNhapService {
    @Override
    public List<HoaDonNhapDto> findAll() {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.HOADONNHAP_FIND_ALL)
                    .build();
            Response res = SocketManager.getInstance().sendRequest(req);
            if (res.getStatus() == 200) {
                return (List<HoaDonNhapDto>) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
}
