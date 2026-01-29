package cn.iocoder.yudao.module.power.controller.admin.feeder;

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

import cn.iocoder.yudao.module.power.controller.admin.feeder.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.feeder.FeederDO;
import cn.iocoder.yudao.module.power.service.feeder.FeederService;

@Tag(name = "管理后台 - 配网馈线信息")
@RestController
@RequestMapping("/power/feeder")
@Validated
public class FeederController {

    @Resource
    private FeederService feederService;

    @PostMapping("/create")
    @Operation(summary = "创建配网馈线信息")
    @PreAuthorize("@ss.hasPermission('power:feeder:create')")
    public CommonResult<Integer> createFeeder(@Valid @RequestBody FeederSaveReqVO createReqVO) {
        return success(feederService.createFeeder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新配网馈线信息")
    @PreAuthorize("@ss.hasPermission('power:feeder:update')")
    public CommonResult<Boolean> updateFeeder(@Valid @RequestBody FeederSaveReqVO updateReqVO) {
        feederService.updateFeeder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除配网馈线信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('power:feeder:delete')")
    public CommonResult<Boolean> deleteFeeder(@RequestParam("id") Integer id) {
        feederService.deleteFeeder(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除配网馈线信息")
                @PreAuthorize("@ss.hasPermission('power:feeder:delete')")
    public CommonResult<Boolean> deleteFeederList(@RequestParam("ids") List<Integer> ids) {
        feederService.deleteFeederListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得配网馈线信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('power:feeder:query')")
    public CommonResult<FeederRespVO> getFeeder(@RequestParam("id") Integer id) {
        FeederDO feeder = feederService.getFeeder(id);
        return success(BeanUtils.toBean(feeder, FeederRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得配网馈线信息分页")
    @PreAuthorize("@ss.hasPermission('power:feeder:query')")
    public CommonResult<PageResult<FeederRespVO>> getFeederPage(@Valid FeederPageReqVO pageReqVO) {
        PageResult<FeederDO> pageResult = feederService.getFeederPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, FeederRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出配网馈线信息 Excel")
    @PreAuthorize("@ss.hasPermission('power:feeder:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportFeederExcel(@Valid FeederPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<FeederDO> list = feederService.getFeederPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "配网馈线信息.xls", "数据", FeederRespVO.class,
                        BeanUtils.toBean(list, FeederRespVO.class));
    }

}