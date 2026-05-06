package service.impl;

import dto.HoaDonDto;
import network.CommandType;
import network.Request;
import network.Response;
import network.SocketManager;
import service.HoaDonService;

public class HoaDonServiceImpl implements HoaDonService {

    @Override
    public void save(HoaDonDto dto) throws Exception {
        Request req = Request.builder()
                .commandType(CommandType.HOADON_SAVE)
                .data(dto)
                .build();
                
        Response res = SocketManager.getInstance().sendRequest(req);
        if (res.getStatus() != 200) {
            throw new Exception(res.getMessage());
        }
    }

    @Override
    public java.util.List<HoaDonDto> findAll() {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.HOADON_FIND_ALL)
                    .build();
            Response res = SocketManager.getInstance().sendRequest(req);
            if (res.getStatus() == 200) {
                return (java.util.List<HoaDonDto>) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new java.util.ArrayList<>();
    }
}
