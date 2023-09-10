package com.ruoyi.mes.mapper;

import java.util.List;
import com.ruoyi.mes.domain.MesPmWorkorder;

/**
 * 生产工单Mapper接口
 * 
 * @author Elon
 * @date 2023-09-03
 */
public interface MesPmWorkorderMapper 
{
    /**
     * 查询生产工单
     * 
     * @param workorderId 生产工单主键
     * @return 生产工单
     */
    public MesPmWorkorder selectMesPmWorkorderByWorkorderId(Long workorderId);

    /**
     * 查询生产工单列表
     * 
     * @param mesPmWorkorder 生产工单
     * @return 生产工单集合
     */
    public List<MesPmWorkorder> selectMesPmWorkorderList(MesPmWorkorder mesPmWorkorder);

    /**
     * 新增生产工单
     * 
     * @param mesPmWorkorder 生产工单
     * @return 结果
     */
    public int insertMesPmWorkorder(MesPmWorkorder mesPmWorkorder);

    /**
     * 修改生产工单
     * 
     * @param mesPmWorkorder 生产工单
     * @return 结果
     */
    public int updateMesPmWorkorder(MesPmWorkorder mesPmWorkorder);

    /**
     * 删除生产工单
     * 
     * @param workorderId 生产工单主键
     * @return 结果
     */
    public int deleteMesPmWorkorderByWorkorderId(Long workorderId);

    /**
     * 批量删除生产工单
     * 
     * @param workorderIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesPmWorkorderByWorkorderIds(Long[] workorderIds);
}
