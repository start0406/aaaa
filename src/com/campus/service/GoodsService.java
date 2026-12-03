package com.campus.service;

import com.campus.dao.GoodsDao;
import com.campus.entity.Goods;
import com.campus.exception.BizException;
import java.util.List;

// 商品业务层：把“规则”集中在 Servlet 与 DAO 之间，Servlet 不再自己写 if 判断
public class GoodsService {

    private static final int TITLE_MAX = 120;
    private final GoodsDao dao = new GoodsDao();

    public List<Goods> listAll() {
        return dao.findAll();
    }

    // 新增：校验后写入，状态由服务端固定为 0（待审核）
    public void add(Goods g) {
        validate(g);
        g.setStatus(0);
        int rows = dao.insert(g);
        if (rows != 1) {
            throw new BizException("新增失败，请稍后重试");
        }
    }

    // 编辑：校验后保存，不允许通过编辑改状态
    public void update(Goods g) {
        validate(g);
        int rows = dao.update(g);
        if (rows != 1) {
            throw new BizException("要修改的商品不存在或已被删除");
        }
    }

    // 审核：只允许 0(待审核) -> 1(通过) / 2(驳回)
    public void audit(int id, int status, String reason) {
        if (status != 1 && status != 2) {
            throw new BizException("审核状态只能是 1 或 2");
        }
        Goods g = dao.findById(id);
        if (g == null) {
            throw new BizException("商品不存在");
        }
        if (g.getStatus() != 0) {
            throw new BizException("该商品当前状态为「" + statusText(g.getStatus()) + "」，不能重复审核");
        }
        String r = (reason == null || reason.trim().isEmpty())
                ? (status == 1 ? "审核通过" : "商品信息不符合平台规定")
                : reason.trim();
        dao.audit(id, status, r);
    }

    // 下架：软删除（status=4），只允许对 0/1 状态的商品操作
    public void offline(int id) {
        Goods g = dao.findById(id);
        if (g == null) {
            throw new BizException("商品不存在");
        }
        if (g.getStatus() == 3 || g.getStatus() == 4) {
            throw new BizException("该商品已下架，无需重复操作");
        }
        int rows = dao.delete(id);   // DAO 内部：UPDATE status=4 WHERE id=? AND status IN (0,1)
        if (rows != 1) {
            throw new BizException("下架失败，状态已变更，请刷新后重试");
        }
    }

    private void validate(Goods g) {
        if (g.getTitle() == null || g.getTitle().trim().isEmpty()) {
            throw new BizException("商品标题不能为空");
        }
        if (g.getTitle().trim().length() > TITLE_MAX) {
            throw new BizException("商品标题不能超过 " + TITLE_MAX + " 个字");
        }
        if (g.getPrice() < 0) {
            throw new BizException("价格不能为负数");
        }
        if (g.getSellerName() == null || g.getSellerName().trim().isEmpty()) {
            throw new BizException("卖家名称不能为空");
        }
        g.setTitle(g.getTitle().trim());
        g.setSellerName(g.getSellerName().trim());
        if (g.getDescription() == null) {
            g.setDescription("");
        }
        if (g.getImage() == null) {
            g.setImage("");
        }
        if (g.getCategory() == null || g.getCategory().trim().isEmpty()) {
            g.setCategory("其他");
        }
    }

    private String statusText(int status) {
        switch (status) {
            case 0: return "待审核";
            case 1: return "已通过";
            case 2: return "已驳回";
            case 3: return "已下架";
            case 4: return "已删除";
            default: return String.valueOf(status);
        }
    }
}
