import network.CommandType;
import network.Request;
import network.Response;
import service.NhanVienService;
import service.impl.NhanVienServiceImpl;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Map;

public class ClientHandler implements Runnable {
    private Socket socket;
    
    // Khởi tạo các Service xử lý logic DB
    private final NhanVienService nhanVienService;
    private final service.SanPhamService sanPhamService;
    private final service.LoaiSanPhamService loaiSanPhamService;
    private final service.NhaCungCapService nhaCungCapService;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        this.nhanVienService = new NhanVienServiceImpl();
        this.sanPhamService = new service.impl.SanPhamServiceImpl();
        this.loaiSanPhamService = new service.impl.LoaiSanPhamServiceImpl();
        this.nhaCungCapService = new service.impl.NhaCungCapServiceImpl();
    }

    @Override
    public void run() {
        try (ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {

            while (true) {
                // Đọc Request từ Client gửi lên
                Request request = (Request) in.readObject();
                Response response = new Response();
                response.setStatus(200);

                switch (request.getCommandType()) {
                    case LOGIN -> {
                        // Nhận username/password kiểu Map từ Client
                        @SuppressWarnings("unchecked")
                        Map<String, String> credentials = (Map<String, String>) request.getData();
                        
                        // Gọi DB
                        dto.NhanVienDto nv = nhanVienService.findByUsernameAndPassword(
                                credentials.get("username"), 
                                credentials.get("password")
                        );
                        
                        // Đóng gói kết quả gửi về
                        response.setData(nv);
                    }
                    
                    case SANPHAM_LOAD_ALL -> {
                        response.setData(sanPhamService.findAll());
                    }
                    case LOAISANPHAM_LOAD_ALL -> {
                        response.setData(loaiSanPhamService.findAll());
                    }
                    case NHACUNGCAP_LOAD_ALL -> {
                        response.setData(nhaCungCapService.findAll());
                    }
                    case HOADON_SAVE -> {
                        dto.HoaDonDto hdDto = (dto.HoaDonDto) request.getData();
                        
                        // Chuyển DTO sang Entity
                        entity.HoaDon hd = new entity.HoaDon();
                        hd.setMaHoaDon(hdDto.getMaHoaDon());
                        hd.setNgayLap(hdDto.getNgayLap());
                        hd.setTongTien(hdDto.getTongTien());
                        hd.setPhuongThuc(hdDto.getPhuongThuc());
                        
                        if (hdDto.getMaNhanVien() != null) {
                            entity.NhanVien nv = new entity.NhanVien();
                            nv.setMaNhanVien(hdDto.getMaNhanVien());
                            hd.setNhanVien(nv);
                        }
                        
                        java.util.List<entity.ChiTietHoaDon> chiTietList = new java.util.ArrayList<>();
                        for (dto.ChiTietHoaDonDto ctDto : hdDto.getChiTietHoaDons()) {
                            entity.ChiTietHoaDon ct = new entity.ChiTietHoaDon();
                            ct.setHoaDon(hd);
                            
                            entity.SanPham sp = new entity.SanPham();
                            sp.setMaSanPham(ctDto.getSanPham().getMaSanPham());
                            ct.setSanPham(sp);
                            
                            ct.setDonGia(ctDto.getDonGia());
                            ct.setSoLuong(ctDto.getSoLuong());
                            ct.setThanhTien(ctDto.getThanhTien());
                            chiTietList.add(ct);
                        }
                        hd.setChiTietHoaDons(chiTietList);
                        
                        // Lưu xuống DB
                        dao.HoaDonDAO hoaDonDAO = new dao.HoaDonDAO();
                        dao.SanPhamDAO sanPhamDAO = new dao.SanPhamDAO();
                        try {
                            hoaDonDAO.save(hd);
                            // Trừ số lượng sản phẩm
                            for (entity.ChiTietHoaDon ct : chiTietList) {
                                entity.SanPham sp = sanPhamDAO.findById(ct.getSanPham().getMaSanPham());
                                if (sp != null) {
                                    sp.setSoLuong(sp.getSoLuong() - ct.getSoLuong());
                                    sanPhamDAO.update(sp);
                                }
                            }
                            response.setStatus(200);
                            response.setMessage("Thanh toán thành công");
                        } catch (Exception e) {
                            e.printStackTrace();
                            response.setStatus(500);
                            response.setMessage("Lỗi lưu hóa đơn: " + e.getMessage());
                        }
                    }
                    case HOADON_FIND_ALL -> {
                        dao.HoaDonDAO hoaDonDAO = new dao.HoaDonDAO();
                        java.util.List<entity.HoaDon> listHD = hoaDonDAO.findAll();
                        java.util.List<dto.HoaDonDto> dtoList = new java.util.ArrayList<>();
                        for (entity.HoaDon hd : listHD) {
                            dto.HoaDonDto dto = new dto.HoaDonDto();
                            dto.setMaHoaDon(hd.getMaHoaDon());
                            dto.setNgayLap(hd.getNgayLap());
                            dto.setTongTien(hd.getTongTien());
                            dto.setPhuongThuc(hd.getPhuongThuc());
                            if (hd.getNhanVien() != null) dto.setMaNhanVien(hd.getNhanVien().getMaNhanVien());
                            
                            java.util.List<dto.ChiTietHoaDonDto> ctDtoList = new java.util.ArrayList<>();
                            if (hd.getChiTietHoaDons() != null) {
                                for (entity.ChiTietHoaDon ct : hd.getChiTietHoaDons()) {
                                    dto.ChiTietHoaDonDto ctDto = new dto.ChiTietHoaDonDto();
                                    ctDto.setDonGia(ct.getDonGia());
                                    ctDto.setSoLuong(ct.getSoLuong());
                                    ctDto.setThanhTien(ct.getThanhTien());
                                    
                                    dto.SanPhamDto spDto = new dto.SanPhamDto();
                                    if (ct.getSanPham() != null) {
                                        spDto.setMaSanPham(ct.getSanPham().getMaSanPham());
                                        spDto.setTenSanPham(ct.getSanPham().getTenSanPham());
                                    }
                                    ctDto.setSanPham(spDto);
                                    ctDtoList.add(ctDto);
                                }
                            }
                            dto.setChiTietHoaDons(ctDtoList);
                            dtoList.add(dto);
                        }
                        response.setData(dtoList);
                    }
                    case HOADONNHAP_FIND_ALL -> {
                        dao.HoaDonNhapDAO hoaDonNhapDAO = new dao.HoaDonNhapDAO();
                        java.util.List<entity.HoaDonNhap> listHDN = hoaDonNhapDAO.findAll();
                        java.util.List<dto.HoaDonNhapDto> dtoList = new java.util.ArrayList<>();
                        for (entity.HoaDonNhap hdn : listHDN) {
                            dto.HoaDonNhapDto dto = new dto.HoaDonNhapDto();
                            dto.setMaDonNhap(hdn.getMaDonNhap());
                            dto.setNgayLap(hdn.getNgayLap());
                            dto.setTongTien(hdn.getTongTien());
                            dtoList.add(dto);
                        }
                        response.setData(dtoList);
                    }
                    case SANPHAM_FIND_BY_ID -> {
                        response.setData(sanPhamService.findById((String) request.getData()));
                    }
                    case SANPHAM_SAVE -> {
                        sanPhamService.save((dto.SanPhamDto) request.getData());
                        response.setMessage("Thêm sản phẩm thành công");
                    }
                    case SANPHAM_UPDATE -> {
                        sanPhamService.update((dto.SanPhamDto) request.getData());
                        response.setMessage("Cập nhật sản phẩm thành công");
                    }
                    case SANPHAM_DELETE -> {
                        sanPhamService.delete((String) request.getData());
                        response.setMessage("Xóa sản phẩm thành công");
                    }
                    case NHANVIEN_LOAD_ALL -> {
                        response.setData(nhanVienService.findAll());
                    }
                    case NHANVIEN_FIND_BY_ID -> {
                        response.setData(nhanVienService.findById((String) request.getData()));
                    }
                    case NHANVIEN_SAVE -> {
                        // Data from client should be a Map or Object containing Dto and matKhau
                        @SuppressWarnings("unchecked")
                        java.util.Map<String, Object> data = (java.util.Map<String, Object>) request.getData();
                        nhanVienService.save((dto.NhanVienDto) data.get("dto"), (String) data.get("matKhau"));
                        response.setMessage("Thêm nhân viên thành công");
                    }
                    case NHANVIEN_UPDATE -> {
                        nhanVienService.update((dto.NhanVienDto) request.getData());
                        response.setMessage("Cập nhật nhân viên thành công");
                    }
                    case NHANVIEN_DELETE -> {
                        nhanVienService.delete((String) request.getData());
                        response.setMessage("Xóa nhân viên thành công");
                    }
                    case NHANVIEN_CHANGE_PASSWORD -> {
                        @SuppressWarnings("unchecked")
                        java.util.Map<String, String> data = (java.util.Map<String, String>) request.getData();
                        nhanVienService.changePassword(data.get("maNhanVien"), data.get("newPassword"));
                        response.setMessage("Đổi mật khẩu thành công");
                    }
                    default -> {
                        response.setStatus(400);
                        response.setMessage("Không hỗ trợ lệnh này");
                    }
                }
                
                // Trả Response về cho Client
                out.writeObject(response);
                out.flush();
            }
        } catch (Exception e) {
            System.out.println("Client đã ngắt kết nối: " + socket.getInetAddress().getHostAddress());
        }
    }
}
