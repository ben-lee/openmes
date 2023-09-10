package com.ruoyi.mes.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.domain.MesPmWorkorder;
import com.ruoyi.mes.service.IMesPmWorkorderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产工单Controller
 * 
 * @author Elon
 * @date 2023-09-03
 */
@RestController
@RequestMapping("/mes/workorder")
public class MesPmWorkorderController extends BaseController
{
    @Autowired
    private IMesPmWorkorderService mesPmWorkorderService;

    /**
     * 查询生产工单列表
     */
    @PreAuthorize("@ss.hasPermi('mes:workorder:list')")
    @GetMapping("/list")
    public TableDataInfo list(MesPmWorkorder mesPmWorkorder)
    {
        startPage();
        List<MesPmWorkorder> list = mesPmWorkorderService.selectMesPmWorkorderList(mesPmWorkorder);
        return getDataTable(list);
    }

    /**
     * 导出生产工单列表
     */
    @PreAuthorize("@ss.hasPermi('mes:workorder:export')")
    @Log(title = "生产工单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MesPmWorkorder mesPmWorkorder)
    {
        List<MesPmWorkorder> list = mesPmWorkorderService.selectMesPmWorkorderList(mesPmWorkorder);
        ExcelUtil<MesPmWorkorder> util = new ExcelUtil<MesPmWorkorder>(MesPmWorkorder.class);
        util.exportExcel(response, list, "生产工单数据");
    }

    /**
     * 获取生产工单详细信息
     */
    @PreAuthorize("@ss.hasPermi('mes:workorder:query')")
    @GetMapping(value = "/{workorderId}")
    public AjaxResult getInfo(@PathVariable("workorderId") Long workorderId)
    {
        return success(mesPmWorkorderService.selectMesPmWorkorderByWorkorderId(workorderId));
    }

    /**
     * 新增生产工单
     */
    @PreAuthorize("@ss.hasPermi('mes:workorder:add')")
    @Log(title = "生产工单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesPmWorkorder mesPmWorkorder)
    {
        return toAjax(mesPmWorkorderService.insertMesPmWorkorder(mesPmWorkorder));
    }

    /**
     * 修改生产工单
     */
    @PreAuthorize("@ss.hasPermi('mes:workorder:edit')")
    @Log(title = "生产工单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesPmWorkorder mesPmWorkorder)
    {
        return toAjax(mesPmWorkorderService.updateMesPmWorkorder(mesPmWorkorder));
    }

    /**
     * 删除生产工单
     */
    @PreAuthorize("@ss.hasPermi('mes:workorder:remove')")
    @Log(title = "生产工单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{workorderIds}")
    public AjaxResult remove(@PathVariable Long[] workorderIds)
    {
        return toAjax(mesPmWorkorderService.deleteMesPmWorkorderByWorkorderIds(workorderIds));
    }
}
