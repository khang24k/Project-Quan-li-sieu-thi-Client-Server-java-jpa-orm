import dao.*;
import entity.*;

import java.util.List;
import java.util.ArrayList;

public class SeedData {
    public static void main(String[] args) {
        System.out.println("BẮT ĐẦU KHỞI TẠO DỮ LIỆU...");

        // DAO khởi tạo
        NhanVienDAO nhanVienDAO = new NhanVienDAO();
        TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO();
        NhaCungCapDAO nhaCungCapDAO = new NhaCungCapDAO();
        LoaiSanPhamDAO loaiSanPhamDAO = new LoaiSanPhamDAO();
        SanPhamDAO sanPhamDAO = new SanPhamDAO();
        KhachHangDAO khachHangDAO = new KhachHangDAO();
        HoaDonNhapDAO hoaDonNhapDAO = new HoaDonNhapDAO();
        HoaDonDAO hoaDonDAO = new HoaDonDAO();
        ChiTietDonNhapDAO chiTietDonNhapDAO = new ChiTietDonNhapDAO();
        ChiTietHoaDonDAO chiTietHoaDonDAO = new ChiTietHoaDonDAO();

        // ===========================
        // 1. XÓA DỮ LIỆU CŨ (Dùng Native Query để tránh lỗi khóa ngoại)
        // ===========================
        System.out.println("XÓA DỮ LIỆU CŨ...");
        try {
            jakarta.persistence.EntityManager em = db.JPAUtil.getEntityManager();
            em.getTransaction().begin();
            em.createNativeQuery("SET FOREIGN_KEY_CHECKS = 0").executeUpdate();
            
            em.createNativeQuery("TRUNCATE TABLE ChiTietHoaDon").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE ChiTietDonNhap").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE HoaDon").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE HoaDonNhap").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE TaiKhoan").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE SanPham").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE LoaiSanPham").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE NhaCungCap").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE KhachHang").executeUpdate();
            em.createNativeQuery("TRUNCATE TABLE NhanVien").executeUpdate();
            
            em.createNativeQuery("SET FOREIGN_KEY_CHECKS = 1").executeUpdate();
            em.getTransaction().commit();
            em.close();
        } catch (Exception ex) {
            System.err.println("Lỗi khi xóa dữ liệu (TRUNCATE): " + ex.getMessage());
            // Fallback: xóa thủ công nếu truncate lỗi
            try {
                deleteAllSafe(chiTietHoaDonDAO.findAll(), chiTietHoaDonDAO);
                deleteAllSafe(chiTietDonNhapDAO.findAll(), chiTietDonNhapDAO);
                deleteAllSafe(hoaDonDAO.findAll(), hoaDonDAO);
                deleteAllSafe(hoaDonNhapDAO.findAll(), hoaDonNhapDAO);
                deleteAllSafe(taiKhoanDAO.findAll(), taiKhoanDAO);
                deleteAllSafe(sanPhamDAO.findAll(), sanPhamDAO);
                deleteAllSafe(loaiSanPhamDAO.findAll(), loaiSanPhamDAO);
                deleteAllSafe(nhaCungCapDAO.findAll(), nhaCungCapDAO);
                deleteAllSafe(khachHangDAO.findAll(), khachHangDAO);
                deleteAllSafe(nhanVienDAO.findAll(), nhanVienDAO);
            } catch (Exception fallbackEx) {
                fallbackEx.printStackTrace();
            }
        }

        // ===========================
        // 2. TẠO DỮ LIỆU MẪU
        // ===========================

        // 2.1 Nhân viên + Tài khoản
        System.out.println("Thêm nhân viên và tài khoản...");
        List<NhanVien> nhanViens = new ArrayList<>();
        nhanViens.add(createNhanVien("admin", "Quản Lý Hệ Thống", "1980-05-15", "0901234567", "TP Hồ Chí Minh", "Quản lý cửa hàng", "ADMIN"));
        nhanViens.add(createNhanVien("user", "Nguyễn Văn A", "1995-08-20", "0912345678", "Hà Nội", "Nhân viên bán hàng", "USER"));
        
        for (NhanVien nv : nhanViens) {
            nhanVienDAO.save(nv);
        }

        // 2.2 Khách hàng
        System.out.println("Thêm khách hàng...");
        List<KhachHang> khachHangs = new ArrayList<>();
        khachHangs.add(createKhachHang("KH001", "Nguyễn Khách A", "0987654321", "khacha@gmail.com", 150.5f));
        khachHangs.add(createKhachHang("KH002", "Trần Khách B", "0978563412", "khachb@yahoo.com", 0f));
        khachHangs.add(createKhachHang("KH003", "Lê Khách C", "0967452301", "khachc@hotmail.com", 50.0f));
        khachHangs.add(createKhachHang("KH004", "Phạm Khách D", "0956341290", "khachd@gmail.com", 300.0f));
        khachHangs.add(createKhachHang("KH005", "Hoàng Khách E", "0945230189", "khache@gmail.com", 20.0f));

        for (KhachHang kh : khachHangs) {
            khachHangDAO.save(kh);
        }

        // 2.3 Loại sản phẩm
        System.out.println("Thêm loại sản phẩm...");
        LoaiSanPham thucPham = LoaiSanPham.builder().maLoai("LSP01").tenLoai("Thực phẩm").build();
        LoaiSanPham dienTu = LoaiSanPham.builder().maLoai("LSP02").tenLoai("Điện tử").build();
        LoaiSanPham giaDung = LoaiSanPham.builder().maLoai("LSP03").tenLoai("Gia dụng").build();
        LoaiSanPham thoiTrang = LoaiSanPham.builder().maLoai("LSP04").tenLoai("Thời trang").build();
        LoaiSanPham doUong = LoaiSanPham.builder().maLoai("LSP05").tenLoai("Đồ uống").build();
        
        loaiSanPhamDAO.save(thucPham);
        loaiSanPhamDAO.save(dienTu);
        loaiSanPhamDAO.save(giaDung);
        loaiSanPhamDAO.save(thoiTrang);
        loaiSanPhamDAO.save(doUong);

        // 2.4 Nhà cung cấp
        System.out.println("Thêm nhà cung cấp...");
        NhaCungCap ncc1 = NhaCungCap.builder().maNhaCungCap("NCC01").tenNhaCungCap("Công ty CP Thực phẩm ABC").diaChi("Hồ Chí Minh").build();
        NhaCungCap ncc2 = NhaCungCap.builder().maNhaCungCap("NCC02").tenNhaCungCap("Tập đoàn Điện tử Sony").diaChi("Hà Nội").build();
        NhaCungCap ncc3 = NhaCungCap.builder().maNhaCungCap("NCC03").tenNhaCungCap("Tổng công ty Gia dụng Sunhouse").diaChi("Hải Phòng").build();
        NhaCungCap ncc4 = NhaCungCap.builder().maNhaCungCap("NCC04").tenNhaCungCap("Công ty May mặc Việt Tiến").diaChi("Đà Nẵng").build();
        NhaCungCap ncc5 = NhaCungCap.builder().maNhaCungCap("NCC05").tenNhaCungCap("Nhà máy Bia Heineken").diaChi("Vũng Tàu").build();

        nhaCungCapDAO.save(ncc1);
        nhaCungCapDAO.save(ncc2);
        nhaCungCapDAO.save(ncc3);
        nhaCungCapDAO.save(ncc4);
        nhaCungCapDAO.save(ncc5);

        // 2.5 Sản phẩm
        System.out.println("Thêm sản phẩm...");
        List<SanPham> sanPhams = new ArrayList<>();
        // Thực phẩm
        sanPhams.add(createSanPham("SP001", "Gạo ST25 5kg", 150000.0, 500, ncc1, thucPham));
        sanPhams.add(createSanPham("SP002", "Thùng Mì Hảo Hảo", 110000.0, 1000, ncc1, thucPham));
        sanPhams.add(createSanPham("SP003", "Dầu ăn Tường An 1L", 45000.0, 200, ncc1, thucPham));
        sanPhams.add(createSanPham("SP004", "Đường kính trắng Biên Hòa 1kg", 20000.0, 300, ncc1, thucPham));
        
        // Điện tử
        sanPhams.add(createSanPham("SP005", "Laptop Dell XPS 15", 35000000.0, 20, ncc2, dienTu));
        sanPhams.add(createSanPham("SP006", "Điện thoại iPhone 14 Pro", 28000000.0, 50, ncc2, dienTu));
        sanPhams.add(createSanPham("SP007", "Tai nghe Sony WH-1000XM5", 7500000.0, 30, ncc2, dienTu));
        sanPhams.add(createSanPham("SP008", "Màn hình LG 27 inch 4K", 8500000.0, 40, ncc2, dienTu));
        
        // Gia dụng
        sanPhams.add(createSanPham("SP009", "Nồi cơm điện Sunhouse", 600000.0, 80, ncc3, giaDung));
        sanPhams.add(createSanPham("SP010", "Bếp từ Kangaroo", 1200000.0, 60, ncc3, giaDung));
        sanPhams.add(createSanPham("SP011", "Máy xay sinh tố Philips", 850000.0, 50, ncc3, giaDung));
        sanPhams.add(createSanPham("SP012", "Chảo chống dính Elmich", 250000.0, 150, ncc3, giaDung));

        // Thời trang
        sanPhams.add(createSanPham("SP013", "Áo sơ mi nam Việt Tiến", 350000.0, 200, ncc4, thoiTrang));
        sanPhams.add(createSanPham("SP014", "Quần âu nam Owen", 450000.0, 150, ncc4, thoiTrang));
        sanPhams.add(createSanPham("SP015", "Áo thun Polo nam", 250000.0, 300, ncc4, thoiTrang));
        sanPhams.add(createSanPham("SP016", "Váy công sở nữ", 500000.0, 100, ncc4, thoiTrang));

        // Đồ uống
        sanPhams.add(createSanPham("SP017", "Thùng Bia Heineken", 420000.0, 200, ncc5, doUong));
        sanPhams.add(createSanPham("SP018", "Thùng Nước ngọt Coca Cola", 190000.0, 150, ncc5, doUong));
        sanPhams.add(createSanPham("SP019", "Thùng Trà xanh Không Độ", 150000.0, 120, ncc5, doUong));
        sanPhams.add(createSanPham("SP020", "Thùng Nước khoáng Lavie", 90000.0, 300, ncc5, doUong));

        // Sản phẩm bổ sung thêm
        sanPhams.add(createSanPham("SP021", "Tương ớt Chinsu 250g", 15000.0, 500, ncc1, thucPham));
        sanPhams.add(createSanPham("SP022", "Nước mắm Nam Ngư 500ml", 35000.0, 400, ncc1, thucPham));
        sanPhams.add(createSanPham("SP023", "Bánh Cosy Marie 400g", 55000.0, 200, ncc1, thucPham));
        sanPhams.add(createSanPham("SP024", "Chuột Logitech G102", 450000.0, 100, ncc2, dienTu));
        sanPhams.add(createSanPham("SP025", "Bàn phím cơ Akko", 1200000.0, 50, ncc2, dienTu));
        sanPhams.add(createSanPham("SP026", "Sạc dự phòng Anker 10000mAh", 600000.0, 80, ncc2, dienTu));
        sanPhams.add(createSanPham("SP027", "Máy sấy tóc Panasonic", 350000.0, 60, ncc3, giaDung));
        sanPhams.add(createSanPham("SP028", "Bàn ủi hơi nước Philips", 750000.0, 40, ncc3, giaDung));
        sanPhams.add(createSanPham("SP029", "Giày thể thao Biti's Hunter", 850000.0, 120, ncc4, thoiTrang));
        sanPhams.add(createSanPham("SP030", "Balo laptop SimpleCarry", 550000.0, 90, ncc4, thoiTrang));
        sanPhams.add(createSanPham("SP031", "Thùng Sữa tươi Vinamilk", 320000.0, 150, ncc5, doUong));
        sanPhams.add(createSanPham("SP032", "Thùng Bò húc Redbull", 250000.0, 200, ncc5, doUong));

        for (SanPham sp : sanPhams) {
            sanPhamDAO.save(sp);
        }


        // In sản phẩm mẫu
        System.out.println("\nDanh sách sản phẩm (mẫu 5 SP đầu):");
        sanPhamDAO.findAll().stream().limit(5).forEach(sp -> {
            System.out.printf(" - %s | %s | %s | %,d VND | SL: %d%n",
                    sp.getMaSanPham(),
                    sp.getTenSanPham(),
                    sp.getLoaiSanPham() != null ? sp.getLoaiSanPham().getTenLoai() : "N/A",
                    sp.getGia().longValue(),
                    sp.getSoLuong());
        });

        System.out.println("\nDỮ LIỆU MẪU ĐÃ ĐƯỢC KHỞI TẠO THÀNH CÔNG!");
        
        db.JPAUtil.close();
    }

    private static <T> void deleteAllSafe(List<T> list, BaseDAO<T> dao) {
        for (T item : list) {
            try {
                dao.delete(item);
            } catch (Exception e) {
                System.err.println("Không thể xóa 1 đối tượng " + item.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }

    private static NhanVien createNhanVien(String maNV, String ten, String ns, String sdt, String dc, String cd, String role) {
        NhanVien nv = NhanVien.builder()
                .maNhanVien(maNV)
                .hoTen(ten)
                .ngaySinh(ns)
                .soDienThoai(sdt)
                .diaChi(dc)
                .chucDanh(cd)
                .role(role)
                .build();
        nv.setTaiKhoan(TaiKhoan.builder().nhanVien(nv).matKhau("1").build());
        return nv;
    }

    private static KhachHang createKhachHang(String maKH, String ten, String sdt, String email, float diem) {
        return KhachHang.builder()
                .maKhachHang(maKH)
                .tenKhachHang(ten)
                .soDienThoai(sdt)
                .mail(email)
                .diemTichLuy(diem)
                .build();
    }

    private static SanPham createSanPham(String maSP, String ten, double gia, int sl, NhaCungCap ncc, LoaiSanPham lsp) {
        return SanPham.builder()
                .maSanPham(maSP)
                .tenSanPham(ten)
                .gia(gia)
                .soLuong(sl)
                .nhaCungCap(ncc)
                .loaiSanPham(lsp)
                .build();
    }

}
