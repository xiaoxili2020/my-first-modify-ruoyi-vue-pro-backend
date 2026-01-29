package cn.iocoder.yudao.module.power.controller.admin.feeder.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 配网馈线信息分页 Request VO")
@Data
public class FeederPageReqVO extends PageParam {

    @Schema(description = "ID", example = "6216")
    private Integer id;

    @Schema(description = "起始变电站名称", example = "芋艿")
    private String startSubstationName;

    @Schema(description = "线路名称", example = "芋艿")
    private String lineName;

    @Schema(description = "维护班组")
    private String maintenanceTeam;

    @Schema(description = "运行状态", example = "1")
    private String operationStatus;

    @Schema(description = "是否投入过全自动FA")
    private Integer isFullAutoFa;

    @Schema(description = "是否投入过半自动FA")
    private Integer isSemiAutoFa;

    @Schema(description = "FA仿真联络线路")
    private String faSimulationLinkLine;

    @Schema(description = "架设方式")
    private String erectionMethod;

    @Schema(description = "杆塔数量", example = "12695")
    private String poleTowerCount;

    @Schema(description = "未投运原因", example = "不香")
    private String nonOperationReason;

    @Schema(description = "是否有效覆盖")
    private Integer isEffectiveCoverage;

    @Schema(description = "有效覆盖时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] effectiveCoverageTime;

    @Schema(description = "FA投运时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] faCommissioningTime;

    @Schema(description = "是否晨操")
    private Integer isMorningExercise;

}