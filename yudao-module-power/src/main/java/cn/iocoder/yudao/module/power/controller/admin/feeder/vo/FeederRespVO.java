package cn.iocoder.yudao.module.power.controller.admin.feeder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 配网馈线信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class FeederRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6216")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "起始变电站名称", example = "芋艿")
    @ExcelProperty("起始变电站名称")
    private String startSubstationName;

    @Schema(description = "线路名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("线路名称")
    private String lineName;

    @Schema(description = "维护班组")
    @ExcelProperty("维护班组")
    private String maintenanceTeam;

    @Schema(description = "运行状态", example = "1")
    @ExcelProperty("运行状态")
    private String operationStatus;

    @Schema(description = "是否投入过全自动FA", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否投入过全自动FA", converter = DictConvert.class)
    @DictFormat("commissioning_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer isFullAutoFa;

    @Schema(description = "是否投入过半自动FA", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否投入过半自动FA", converter = DictConvert.class)
    @DictFormat("commissioning_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer isSemiAutoFa;

    @Schema(description = "FA仿真联络线路")
    @ExcelProperty("FA仿真联络线路")
    private String faSimulationLinkLine;

    @Schema(description = "架设方式")
    @ExcelProperty("架设方式")
    private String erectionMethod;

    @Schema(description = "杆塔数量", example = "12695")
    @ExcelProperty("杆塔数量")
    private String poleTowerCount;

    @Schema(description = "未投运原因", example = "不香")
    @ExcelProperty("未投运原因")
    private String nonOperationReason;

    @Schema(description = "是否有效覆盖", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否有效覆盖", converter = DictConvert.class)
    @DictFormat("commissioning_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer isEffectiveCoverage;

    @Schema(description = "有效覆盖时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("有效覆盖时间")
    private LocalDateTime effectiveCoverageTime;

    @Schema(description = "FA投运时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "FA投运时间", converter = DictConvert.class)
    @DictFormat("commissioning_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private LocalDateTime faCommissioningTime;

    @Schema(description = "是否晨操", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否晨操")
    private Integer isMorningExercise;

}