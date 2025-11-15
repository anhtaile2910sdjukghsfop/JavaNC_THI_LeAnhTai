package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.TheLoai;

/**
 *
 * @author ADMIN
 */
public class TheLoaiDAO {
    Connection conn;
    PreparedStatement ps;
    ResultSet rs;
    
    public ArrayList<TheLoai> getAll() {
        ArrayList<TheLoai> ds = new ArrayList<>();
        String sql = "select * from TheLoai";
        conn = new DbContext().getConnection();
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new TheLoai(rs.getInt(1), rs.getString(2)));
            }
        } catch (Exception ex) {
            System.out.println("Loi:" + ex.toString());
        }
        return ds;    
    }
    
    public TheLoai getTheLoaiByMaLoai(int maLoai) {
        TheLoai tl = null;
        String sql = "select * from TheLoai where MaLoai = ?";
        conn = new DbContext().getConnection();
        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, maLoai);
            rs = ps.executeQuery();
            if (rs.next()) {
                tl = new TheLoai(rs.getInt(1), rs.getString(2));
            }
        } catch (Exception ex) {
            System.out.println("Loi:" + ex.toString());
        }
        return tl;
    }
}

