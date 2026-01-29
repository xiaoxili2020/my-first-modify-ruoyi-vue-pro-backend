package cn.iocoder.yudao.module.power.controller.admin.lzbreak;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.power.controller.admin.lzbreak.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.lzbreak.LzBreakDO;
import cn.iocoder.yudao.module.power.service.lzbreak.LzBreakService;

@Tag(name = "管理后台 - 馈线量子开关信息")
@RestController
@RequestMapping("/power/lz-break")
@Validated
public class LzBreakController {

    @Resource
    private LzBreakService lzBreakService;

    @PostMapping("/create")
    @Operation(summary = "创建馈线量子开关信息")
    @PreAuthorize("@ss.hasPermission('power:lz-break:create')")
    public CommonResult<Integer> createLzBreak(@Valid @RequestBody LzBreakSaveReqVO createReqVO) {
        return success(lzBreakService.createLzBreak(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新馈线量子开关信息")
    @PreAuthorize("@ss.hasPermission('power:lz-break:update')")
    public CommonResult<Boolean> updateLzBreak(@Valid @RequestBody LzBreakSaveReqVO updateReqVO) {
        lzBreakService.updateLzBreak(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除馈线量子开关信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('power:lz-break:delete')")
    public CommonResult<Boolean> deleteLzBreak(@RequestParam("id") Integer id) {
        lzBreakService.deleteLzBreak(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除馈线量子开关信息")
                @PreAuthorize("@ss.hasPermission('power:lz-break:delete')")
    public CommonResult<Boolean> deleteLzBreakList(@RequestParam("ids") List<Integer> ids) {
        lzBreakService.deleteLzBreakListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得馈线量子开关信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('power:lz-break:query')")
    public CommonResult<LzBreakRespVO> getLzBreak(@RequestParam("id") Integer id) {
        LzBreakDO lzBreak = lzBreakService.getLzBreak(id);
        return success(BeanUtils.toBean(lzBreak, LzBreakRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得馈线量子开关信息分页")
    @PreAuthorize("@ss.hasPermission('power:lz-break:query')")
    public CommonResult<PageResult<LzBreakRespVO>> getLzBreakPage(@Valid LzBreakPageReqVO pageReqVO) {
        PageResult<LzBreakDO> pageResult = lzBreakService.getLzBreakPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LzBreakRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出馈线量子开关信息 Excel")
    @PreAuthorize("@ss.hasPermission('power:lz-break:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLzBreakExcel(@Valid LzBreakPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LzBreakDO> list = lzBreakService.getLzBreakPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "馈线量子开关信息.xls", "数据", LzBreakRespVO.class,
                        BeanUtils.toBean(list, LzBreakRespVO.class));
    }

}