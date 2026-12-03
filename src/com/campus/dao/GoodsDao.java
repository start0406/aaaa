package com.campus.dao;

import com.campus.entity.Goods;
import com.campus.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GoodsDao {

    // 查询全部商品
    public List<Goods> findAll() {
        List<Goods> list = new ArrayList<Goods>();
        String sql = "SELECT * FROM goods ORDER BY create_time DESC, id DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    // 根据ID查询商品
    public Goods findById(int id) {
        String sql = "SELECT * FROM goods WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return null;
    }

    // 新增商品
    public int insert(Goods g) {
        String sql = "INSERT INTO goods(title,description,price,category,image,seller_id,seller_name,status,create_time) "
                + "VALUES(?,?,?,?,?,?,?,0,NOW())";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, g.getTitle());
            ps.setString(2, g.getDescription());
            ps.setDouble(3, g.getPrice());
            ps.setString(4, g.getCategory());
            ps.setString(5, g.getImage());
            ps.setInt(6, g.getSellerId());
            ps.setString(7, g.getSellerName());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, null);
        }
        return 0;
    }

    // 更新商品
    public int update(Goods g) {
        String sql = "UPDATE goods SET title=?,description=?,price=?,category=?,image=? WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, g.getTitle());
            ps.setString(2, g.getDescription());
            ps.setDouble(3, g.getPrice());
            ps.setString(4, g.getCategory());
            ps.setString(5, g.getImage());
            ps.setInt(6, g.getId());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, null);
        }
        return 0;
    }

    // 下架（软删除）：只允许 0(待审核)/1(已通过) 的商品被下架为 4(已删除)
    // 这里再做一次状态校验，防止绕过 Service 直接调 DAO 时改掉已驳回/已下架的数据
    public int delete(int id) {
        String sql = "UPDATE goods SET status=4, audit_reason='管理员下架', audit_time=NOW() "
                + "WHERE id=? AND status IN (0,1)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, null);
        }
        return 0;
    }

    // 审核商品（通过/驳回/下架）
    public int audit(int id, int status, String reason) {
        String sql = "UPDATE goods SET status=?, audit_reason=?, audit_time=NOW() WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, status);
            ps.setString(2, reason);
            ps.setInt(3, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, null);
        }
        return 0;
    }

    // 商品总数
    public int countAll() {
        return count("SELECT COUNT(*) FROM goods");
    }

    // 按状态统计
    public int countByStatus(int status) {
        return count("SELECT COUNT(*) FROM goods WHERE status=?", status);
    }

    // 通用统计方法
    private int count(String sql, Object... params) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return 0;
    }

    // 结果集 -> 实体
    private Goods mapRow(ResultSet rs) throws SQLException {
        Goods g = new Goods();
        g.setId(rs.getInt("id"));
        g.setTitle(rs.getString("title"));
        g.setDescription(rs.getString("description"));
        g.setPrice(rs.getDouble("price"));
        g.setCategory(rs.getString("category"));
        g.setImage(rs.getString("image"));
        g.setSellerId(rs.getInt("seller_id"));
        g.setSellerName(rs.getString("seller_name"));
        g.setStatus(rs.getInt("status"));
        g.setAuditReason(rs.getString("audit_reason"));
        g.setCreateTime(DBUtil.formatTime(rs, "create_time"));
        g.setAuditTime(DBUtil.formatTime(rs, "audit_time"));
        return g;
    }
}
