package com.campus.util;

import java.io.InputStream;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Properties;

// 数据库连接工具类：配置外置到 jdbc.properties，可用环境变量覆盖
public class DBUtil {

    private static final String DRIVER;
    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        Properties p = new Properties();
        try (InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("jdbc.properties")) {
            if (in != null) {
                p.load(new java.io.InputStreamReader(in, "UTF-8"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        DRIVER = pick("db.driver", "DB_DRIVER", p, "com.mysql.cj.jdbc.Driver");
        URL = pick("db.url", "DB_URL", p,
                "jdbc:mysql://localhost:3306/campus_secondhand?useUnicode=true&characterEncoding=UTF-8&useSSL=false&serverTimezone=Asia/Shanghai");
        USER = pick("db.user", "DB_USER", p, "root");
        PASSWORD = pick("db.password", "DB_PASSWORD", p, "root");

        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("未找到 JDBC 驱动：" + DRIVER + "，请确认 WEB-INF/lib 下已放入 mysql-connector-j");
        }
    }

    // 优先级：系统属性 > 环境变量 > properties 文件 > 默认值
    private static String pick(String key, String envKey, Properties p, String def) {
        String v = System.getProperty(key);
        if (v == null || v.trim().isEmpty()) {
            v = System.getenv(envKey);
        }
        if (v == null || v.trim().isEmpty()) {
            v = p.getProperty(key);
        }
        return (v == null || v.trim().isEmpty()) ? def : v.trim();
    }

    public static String getUrl() { return URL; }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
    }

    public static String formatTime(ResultSet rs, String column) {
        try {
            Timestamp t = rs.getTimestamp(column);
            if (t == null) return "";
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(t);
        } catch (SQLException e) {
            return "";
        }
    }
}
