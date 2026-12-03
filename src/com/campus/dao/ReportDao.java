package com.campus.dao;

import com.campus.entity.Report;
import com.campus.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportDao {

    // 查询全部举报
    public List<Report> findAll() {
        List<Report> list = new ArrayList<Report>();
        String sql = "SELECT * FROM report ORDER BY create_time DESC, id DESC";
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

    // 处理举报（核实/驳回）
    public int handle(int id, int status, String result) {
        String sql = "UPDATE report SET status=?, handle_result=?, handle_time=NOW() WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, status);
            ps.setString(2, result);
            ps.setInt(3, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, null);
        }
        return 0;
    }

    // 举报总数
    public int countAll() {
        return count("SELECT COUNT(*) FROM report");
    }

    // 按状态统计
    public int countByStatus(int status) {
        return count("SELECT COUNT(*) FROM report WHERE status=?", status);
    }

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

    private Report mapRow(ResultSet rs) throws SQLException {
        Report r = new Report();
        r.setId(rs.getInt("id"));
        r.setGoodsId(rs.getInt("goods_id"));
        r.setGoodsTitle(rs.getString("goods_title"));
        r.setReporterId(rs.getInt("reporter_id"));
        r.setReporterName(rs.getString("reporter_name"));
        r.setReason(rs.getString("reason"));
        r.setDetail(rs.getString("detail"));
        r.setStatus(rs.getInt("status"));
        r.setHandleResult(rs.getString("handle_result"));
        r.setCreateTime(DBUtil.formatTime(rs, "create_time"));
        r.setHandleTime(DBUtil.formatTime(rs, "handle_time"));
        return r;
    }
}
