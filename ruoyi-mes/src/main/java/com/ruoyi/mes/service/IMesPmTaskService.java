package com.ruoyi.mes.service;

import java.util.List;
import com.ruoyi.mes.domain.MesPmTask;

/**
 * 预装生产计划Service接口
 * 
 * @author Elon
 * @date 2023-09-02
 */
public interface IMesPmTaskService 
{
    /**
     * 查询预装生产计划
     * 
     * @param taskId 预装生产计划主键
     * @return 预装生产计划
     */
    public MesPmTask selectMesPmTaskByTaskId(Long taskId);

    /**
     * 查询预装生产计划列表
     * 
     * @param mesPmTask 预装生产计划
     * @return 预装生产计划集合
     */
    public List<MesPmTask> selectMesPmTaskList(MesPmTask mesPmTask);

    /**
     * 新增预装生产计划
     * 
     * @param mesPmTask 预装生产计划
     * @return 结果
     */
    public int insertMesPmTask(MesPmTask mesPmTask);

    /**
     * 修改预装生产计划
     * 
     * @param mesPmTask 预装生产计划
     * @return 结果
     */
    public int updateMesPmTask(MesPmTask mesPmTask);

    /**
     * 批量删除预装生产计划
     * 
     * @param taskIds 需要删除的预装生产计划主键集合
     * @return 结果
     */
    public int deleteMesPmTaskByTaskIds(Long[] taskIds);

    /**
     * 删除预装生产计划信息
     * 
     * @param taskId 预装生产计划主键
     * @return 结果
     */
    public int deleteMesPmTaskByTaskId(Long taskId);
}
