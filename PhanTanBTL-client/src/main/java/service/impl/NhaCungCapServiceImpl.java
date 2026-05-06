package service.impl;

import dto.NhaCungCapDto;
import network.CommandType;
import network.Request;
import network.Response;
import network.SocketManager;
import service.NhaCungCapService;

import java.util.ArrayList;
import java.util.List;

public class NhaCungCapServiceImpl implements NhaCungCapService {
    @Override
    public List<NhaCungCapDto> findAll() {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.NHACUNGCAP_LOAD_ALL)
                    .build();
            Response res = SocketManager.getInstance().sendRequest(req);
            if (res.getStatus() == 200) {
                return (List<NhaCungCapDto>) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    @Override
    public NhaCungCapDto findById(String maNhaCungCap) {
        return null;
    }


}
