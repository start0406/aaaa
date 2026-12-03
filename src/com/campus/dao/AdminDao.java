package com.campus.dao;

import com.campus.entity.Admin;
import com.campus.util.DBUtil;
import java.sql.*;

public class AdminDao {

    // 根据用户名密码查询管理员
    public Admin login(String username, String password) {
        Admin admin = null;
        String sql = "SELECT * FROM admin WHERE username=? AND password=?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                admin = new Admin();
                admin.setId(rs.getInt("id"));
                admin.setUsername(rs.getString("username"));
                admin.setPassword(rs.getString("password"));
                admin.setRealName(rs.getString("real_name"));
                admin.setCreateTime(DBUtil.formatTime(rs, "create_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return admin;
    }
}
