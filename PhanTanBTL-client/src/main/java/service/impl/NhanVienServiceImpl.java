package service.impl;

import dto.NhanVienDto;
import network.CommandType;
import network.Request;
import network.Response;
import network.SocketManager;
import service.NhanVienService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class NhanVienServiceImpl implements NhanVienService {

    @Override
    public NhanVienDto findByUsernameAndPassword(String username, String password) {
        try {
            Map<String, String> data = new HashMap<>();
            data.put("username", username);
            data.put("password", password);
            
            Request req = Request.builder()
                    .commandType(CommandType.LOGIN)
                    .data(data)
                    .build();
            
            Response res = SocketManager.getInstance().sendRequest(req);
            
            if (res.getStatus() == 200) {
                return (NhanVienDto) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<NhanVienDto> findAll() {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.NHANVIEN_LOAD_ALL)
                    .build();
            Response res = SocketManager.getInstance().sendRequest(req);
            if (res.getStatus() == 200) {
                return (List<NhanVienDto>) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    @Override
    public NhanVienDto findById(String maNhanVien) {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.NHANVIEN_FIND_BY_ID)
                    .data(maNhanVien)
                    .build();
            Response res = SocketManager.getInstance().sendRequest(req);
            if (res.getStatus() == 200) {
                return (NhanVienDto) res.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void save(NhanVienDto dto, String matKhau) {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("dto", dto);
            data.put("matKhau", matKhau);
            Request req = Request.builder()
                    .commandType(CommandType.NHANVIEN_SAVE)
                    .data(data)
                    .build();
            SocketManager.getInstance().sendRequest(req);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(NhanVienDto dto) {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.NHANVIEN_UPDATE)
                    .data(dto)
                    .build();
            SocketManager.getInstance().sendRequest(req);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String maNhanVien) {
        try {
            Request req = Request.builder()
                    .commandType(CommandType.NHANVIEN_DELETE)
                    .data(maNhanVien)
                    .build();
            SocketManager.getInstance().sendRequest(req);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void changePassword(String maNhanVien, String newPassword) {
        try {
            Map<String, String> data = new HashMap<>();
            data.put("maNhanVien", maNhanVien);
            data.put("newPassword", newPassword);
            Request req = Request.builder()
                    .commandType(CommandType.NHANVIEN_CHANGE_PASSWORD)
                    .data(data)
                    .build();
            SocketManager.getInstance().sendRequest(req);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
