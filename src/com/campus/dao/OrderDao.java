package com.campus.dao;

import com.campus.entity.Order;
import com.campus.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    // 查询全部订单（order 是关键字，必须加反引号）
    public List<Order> findAll() {
        List<Order> list = new ArrayList<Order>();
        String sql = "SELECT * FROM `order` ORDER BY create_time DESC, id DESC";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Order o = new Order();
                o.setId(rs.getInt("id"));
                o.setOrderNo(rs.getString("order_no"));
                o.setGoodsId(rs.getInt("goods_id"));
                o.setGoodsTitle(rs.getString("goods_title"));
                o.setBuyerId(rs.getInt("buyer_id"));
                o.setBuyerName(rs.getString("buyer_name"));
                o.setSellerId(rs.getInt("seller_id"));
                o.setSellerName(rs.getString("seller_name"));
                o.setPrice(rs.getDouble("price"));
                o.setStatus(rs.getInt("status"));
                o.setCreateTime(DBUtil.formatTime(rs, "create_time"));
                list.add(o);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    // 订单总数
    public int countAll() {
        String sql = "SELECT COUNT(*) FROM `order`";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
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
}
