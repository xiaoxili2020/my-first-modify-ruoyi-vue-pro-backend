package cn.iocoder.yudao.module.power.controller.admin.dtu;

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

import cn.iocoder.yudao.module.power.controller.admin.dtu.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.dtu.DtuDO;
import cn.iocoder.yudao.module.power.service.dtu.DtuService;

@Tag(name = "管理后台 - 配网设备DTU信息")
@RestController
@RequestMapping("/power/dtu")
@Validated
public class DtuController {

    @Resource
    private DtuService dtuService;

    @PostMapping("/create")
    @Operation(summary = "创建配网设备DTU信息")
    @PreAuthorize("@ss.hasPermission('power:dtu:create')")
    public CommonResult<Integer> createDtu(@Valid @RequestBody DtuSaveReqVO createReqVO) {
        return success(dtuService.createDtu(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新配网设备DTU信息")
    @PreAuthorize("@ss.hasPermission('power:dtu:update')")
    public CommonResult<Boolean> updateDtu(@Valid @RequestBody DtuSaveReqVO updateReqVO) {
        dtuService.updateDtu(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除配网设备DTU信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('power:dtu:delete')")
    public CommonResult<Boolean> deleteDtu(@RequestParam("id") Integer id) {
        dtuService.deleteDtu(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除配网设备DTU信息")
                @PreAuthorize("@ss.hasPermission('power:dtu:delete')")
    public CommonResult<Boolean> deleteDtuList(@RequestParam("ids") List<Integer> ids) {
        dtuService.deleteDtuListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得配网设备DTU信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('power:dtu:query')")
    public CommonResult<DtuRespVO> getDtu(@RequestParam("id") Integer id) {
        DtuDO dtu = dtuService.getDtu(id);
        return success(BeanUtils.toBean(dtu, DtuRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得配网设备DTU信息分页")
    @PreAuthorize("@ss.hasPermission('power:dtu:query')")
    public CommonResult<PageResult<DtuRespVO>> getDtuPage(@Valid DtuPageReqVO pageReqVO) {
        PageResult<DtuDO> pageResult = dtuService.getDtuPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DtuRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出配网设备DTU信息 Excel")
    @PreAuthorize("@ss.hasPermission('power:dtu:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDtuExcel(@Valid DtuPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DtuDO> list = dtuService.getDtuPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "配网设备DTU信息.xls", "数据", DtuRespVO.class,
                        BeanUtils.toBean(list, DtuRespVO.class));
    }

}