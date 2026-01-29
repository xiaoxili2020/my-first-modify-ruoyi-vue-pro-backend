package cn.iocoder.yudao.module.power.controller.admin.substation;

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

import cn.iocoder.yudao.module.power.controller.admin.substation.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.substation.SubstationDO;
import cn.iocoder.yudao.module.power.service.substation.SubstationService;

@Tag(name = "管理后台 - 变电站信息")
@RestController
@RequestMapping("/power/substation")
@Validated
public class SubstationController {

    @Resource
    private SubstationService substationService;

    @PostMapping("/create")
    @Operation(summary = "创建变电站信息")
    @PreAuthorize("@ss.hasPermission('power:substation:create')")
    public CommonResult<Integer> createSubstation(@Valid @RequestBody SubstationSaveReqVO createReqVO) {
        return success(substationService.createSubstation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新变电站信息")
    @PreAuthorize("@ss.hasPermission('power:substation:update')")
    public CommonResult<Boolean> updateSubstation(@Valid @RequestBody SubstationSaveReqVO updateReqVO) {
        substationService.updateSubstation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除变电站信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('power:substation:delete')")
    public CommonResult<Boolean> deleteSubstation(@RequestParam("id") Integer id) {
        substationService.deleteSubstation(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除变电站信息")
                @PreAuthorize("@ss.hasPermission('power:substation:delete')")
    public CommonResult<Boolean> deleteSubstationList(@RequestParam("ids") List<Integer> ids) {
        substationService.deleteSubstationListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得变电站信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('power:substation:query')")
    public CommonResult<SubstationRespVO> getSubstation(@RequestParam("id") Integer id) {
        SubstationDO substation = substationService.getSubstation(id);
        return success(BeanUtils.toBean(substation, SubstationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得变电站信息分页")
    @PreAuthorize("@ss.hasPermission('power:substation:query')")
    public CommonResult<PageResult<SubstationRespVO>> getSubstationPage(@Valid SubstationPageReqVO pageReqVO) {
        PageResult<SubstationDO> pageResult = substationService.getSubstationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SubstationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出变电站信息 Excel")
    @PreAuthorize("@ss.hasPermission('power:substation:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSubstationExcel(@Valid SubstationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SubstationDO> list = substationService.getSubstationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "变电站信息.xls", "数据", SubstationRespVO.class,
                        BeanUtils.toBean(list, SubstationRespVO.class));
    }

}