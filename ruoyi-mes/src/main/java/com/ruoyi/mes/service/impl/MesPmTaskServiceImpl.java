package com.ruoyi.mes.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.mapper.MesPmTaskMapper;
import com.ruoyi.mes.domain.MesPmTask;
import com.ruoyi.mes.service.IMesPmTaskService;

/**
 * 预装生产计划Service业务层处理
 * 
 * @author Elon
 * @date 2023-09-02
 */
@Service
public class MesPmTaskServiceImpl implements IMesPmTaskService 
{
    @Autowired
    private MesPmTaskMapper mesPmTaskMapper;

    /**
     * 查询预装生产计划
     * 
     * @param taskId 预装生产计划主键
     * @return 预装生产计划
     */
    @Override
    public MesPmTask selectMesPmTaskByTaskId(Long taskId)
    {
        return mesPmTaskMapper.selectMesPmTaskByTaskId(taskId);
    }

    /**
     * 查询预装生产计划列表
     * 
     * @param mesPmTask 预装生产计划
     * @return 预装生产计划
     */
    @Override
    public List<MesPmTask> selectMesPmTaskList(MesPmTask mesPmTask)
    {
        return mesPmTaskMapper.selectMesPmTaskList(mesPmTask);
    }

    /**
     * 新增预装生产计划
     * 
     * @param mesPmTask 预装生产计划
     * @return 结果
     */
    @Override
    public int insertMesPmTask(MesPmTask mesPmTask)
    {
        mesPmTask.setCreateTime(DateUtils.getNowDate());
        return mesPmTaskMapper.insertMesPmTask(mesPmTask);
    }

    /**
     * 修改预装生产计划
     * 
     * @param mesPmTask 预装生产计划
     * @return 结果
     */
    @Override
    public int updateMesPmTask(MesPmTask mesPmTask)
    {
        mesPmTask.setUpdateTime(DateUtils.getNowDate());
        return mesPmTaskMapper.updateMesPmTask(mesPmTask);
    }

    /**
     * 批量删除预装生产计划
     * 
     * @param taskIds 需要删除的预装生产计划主键
     * @return 结果
     */
    @Override
    public int deleteMesPmTaskByTaskIds(Long[] taskIds)
    {
        return mesPmTaskMapper.deleteMesPmTaskByTaskIds(taskIds);
    }

    /**
     * 删除预装生产计划信息
     * 
     * @param taskId 预装生产计划主键
     * @return 结果
     */
    @Override
    public int deleteMesPmTaskByTaskId(Long taskId)
    {
        return mesPmTaskMapper.deleteMesPmTaskByTaskId(taskId);
    }
}
