package dao;

import db.JPAUtil;
import entity.SanPham;
import entity.NhaCungCap;
import entity.LoaiSanPham;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class SanPhamDAO extends BaseDAO<SanPham> {
    public SanPhamDAO() {
        super(SanPham.class);
    }

    public void deleteSanPham(String id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();

            SanPham sp = em.createQuery("SELECT s FROM SanPham s WHERE s.maSanPham = :id", SanPham.class)
                    .setParameter("id", id)
                    .getSingleResult();

            if (sp != null) {
                System.out.println("Tìm thấy sản phẩm: " + sp);
                em.remove(sp);
                System.out.println("Xóa thành công sản phẩm: " + id);
            } else {
                System.out.println(" Không tìm thấy sản phẩm: " + id);
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            System.out.println(" Lỗi khi xóa sản phẩm: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void save(SanPham entity) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            // Gắn lại (attach) các thực thể liên kết để tránh lỗi detached entity passed to persist
            if (entity.getNhaCungCap() != null && entity.getNhaCungCap().getMaNhaCungCap() != null) {
                entity.setNhaCungCap(em.find(NhaCungCap.class, entity.getNhaCungCap().getMaNhaCungCap()));
            }
            if (entity.getLoaiSanPham() != null && entity.getLoaiSanPham().getMaLoai() != null) {
                entity.setLoaiSanPham(em.find(LoaiSanPham.class, entity.getLoaiSanPham().getMaLoai()));
            }
            em.persist(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            e.printStackTrace();
            throw e;
        } finally {
            em.close();
        }
    }

    public SanPham findById(String id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                            "SELECT sp FROM SanPham sp " +
                                    "LEFT JOIN FETCH sp.nhaCungCap " +
                                    "LEFT JOIN FETCH sp.loaiSanPham " +
                                    "WHERE sp.maSanPham = :id",
                            SanPham.class)
                    .setParameter("id", id)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
}
