package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.SanPham;

/**
 *
 * @author ADMIN
 */
public class SanPhamDAO {
    Connection conn;
    PreparedStatement ps;
    ResultSet rs;

    // Lấy 6 sản phẩm khuyến mãi sắp xếp theo giá giảm dần
    public ArrayList<SanPham> getTop6KhuyenMai() {
        ArrayList<SanPham> ds = new ArrayList<>();
        // Thử cả hai cách: KhuyenMai = 1 hoặc KhuyenMai = 'true' hoặc CAST(KhuyenMai AS INT) = 1
        String sql = "select top 6 MaSP, TenSP, DonGia, Hinh, MaLoai, NgayCapNhat, KhuyenMai from SanPham where CAST(KhuyenMai AS INT) = 1 order by DonGia desc";
        conn = new DbContext().getConnection();
        try {
            if (conn != null) {
                // Test: Kiểm tra xem có dữ liệu trong bảng không
                PreparedStatement testPs = conn.prepareStatement("SELECT COUNT(*) FROM SanPham");
                ResultSet testRs = testPs.executeQuery();
                if (testRs.next()) {
                    int total = testRs.getInt(1);
                    System.out.println("Tong so san pham trong database: " + total);
                }
                testRs.close();
                testPs.close();
                
                // Test: Kiểm tra số sản phẩm khuyến mãi
                PreparedStatement testKmPs = conn.prepareStatement("SELECT COUNT(*) FROM SanPham WHERE CAST(KhuyenMai AS INT) = 1");
                ResultSet testKmRs = testKmPs.executeQuery();
                if (testKmRs.next()) {
                    int totalKm = testKmRs.getInt(1);
                    System.out.println("Tong so san pham khuyen mai: " + totalKm);
                }
                testKmRs.close();
                testKmPs.close();
                
                ps = conn.prepareStatement(sql);
                rs = ps.executeQuery();
                int count = 0;
                while (rs.next()) {
                    count++;
                    ds.add(new SanPham(rs.getInt("MaSP"), rs.getString("TenSP"), rs.getFloat("DonGia"), 
                            rs.getString("Hinh"), rs.getInt("MaLoai"), rs.getDate("NgayCapNhat"), rs.getBoolean("KhuyenMai")));
                }
                System.out.println("Da lay duoc " + count + " san pham khuyen mai");
            } else {
                System.out.println("Loi: Khong ket noi duoc database!");
            }
        } catch (Exception ex) {
            System.out.println("Loi getTop6KhuyenMai: " + ex.toString());
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return ds;
    }    
    
    // Lấy sản phẩm theo thể loại
    public ArrayList<SanPham> laySanPhamTheoLoai(int maLoai) {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "select MaSP, TenSP, DonGia, Hinh, MaLoai, NgayCapNhat, KhuyenMai from SanPham where MaLoai = ?";
        conn = new DbContext().getConnection();
        try {
            if (conn != null) {
                ps = conn.prepareStatement(sql);
                ps.setInt(1, maLoai);
                rs = ps.executeQuery();
                while (rs.next()) {
                    ds.add(new SanPham(rs.getInt("MaSP"), rs.getString("TenSP"), rs.getFloat("DonGia"), 
                            rs.getString("Hinh"), rs.getInt("MaLoai"), rs.getDate("NgayCapNhat"), rs.getBoolean("KhuyenMai")));
                }
            } else {
                System.out.println("Loi: Khong ket noi duoc database!");
            }
        } catch (Exception ex) {
            System.out.println("Loi:" + ex.toString());
            ex.printStackTrace();
        }
        return ds;
    }
    
    // Đếm số lượng sản phẩm theo thể loại
    public int demSanPhamTheoLoai(int maLoai) {
        int count = 0;
        String sql = "select count(*) from SanPham where MaLoai = ?";
        conn = new DbContext().getConnection();
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, maLoai);
            rs = ps.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (Exception ex) {
            System.out.println("Loi:" + ex.toString());
        }
        return count;
    }
}

