package cn.iocoder.yudao.module.power.controller.admin.feeder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 配网馈线信息新增/修改 Request VO")
@Data
public class FeederSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6216")
    private Integer id;

    @Schema(description = "起始变电站名称", example = "芋艿")
    private String startSubstationName;

    @Schema(description = "线路名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "线路名称不能为空")
    private String lineName;

    @Schema(description = "维护班组")
    private String maintenanceTeam;

    @Schema(description = "运行状态", example = "1")
    private String operationStatus;

    @Schema(description = "是否投入过全自动FA", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否投入过全自动FA不能为空")
    private Integer isFullAutoFa;

    @Schema(description = "是否投入过半自动FA", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否投入过半自动FA不能为空")
    private Integer isSemiAutoFa;

    @Schema(description = "FA仿真联络线路")
    private String faSimulationLinkLine;

    @Schema(description = "架设方式")
    private String erectionMethod;

    @Schema(description = "杆塔数量", example = "12695")
    private String poleTowerCount;

    @Schema(description = "未投运原因", example = "不香")
    private String nonOperationReason;

    @Schema(description = "是否有效覆盖", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否有效覆盖不能为空")
    private Integer isEffectiveCoverage;

    @Schema(description = "有效覆盖时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "有效覆盖时间不能为空")
    private LocalDateTime effectiveCoverageTime;

    @Schema(description = "FA投运时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "FA投运时间不能为空")
    private LocalDateTime faCommissioningTime;

    @Schema(description = "是否晨操", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否晨操不能为空")
    private Integer isMorningExercise;

}