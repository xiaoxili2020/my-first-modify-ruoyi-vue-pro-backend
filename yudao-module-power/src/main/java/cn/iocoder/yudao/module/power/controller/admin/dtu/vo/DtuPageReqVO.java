package cn.iocoder.yudao.module.power.controller.admin.dtu.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 配网设备DTU信息分页 Request VO")
@Data
public class DtuPageReqVO extends PageParam {

    @Schema(description = "ID", example = "3160")
    private Integer id;

    @Schema(description = "所属馈线名称", example = "李四")
    private String belongingLineName;

    @Schema(description = "属地所")
    private String jurisdictionStation;

    @Schema(description = "设备名称", example = "王五")
    private String name;

    @Schema(description = "是否可以遥控")
    private Integer isRemoteControllable;

    @Schema(description = "是否落位")
    private Integer isPositioned;

    @Schema(description = "主站建库")
    private Integer isMainStationStored;

    @Schema(description = "证书是否导入")
    private Integer isCertificateImported;

    @Schema(description = "是否上线")
    private Integer isOnline;

    @Schema(description = "动态数据")
    private Integer dynamicData;

    @Schema(description = "点表是否已统一")
    private Integer isPointTableUnified;

    @Schema(description = "是否二遥联调")
    private Integer isTwoRemoteCommissioned;

    @Schema(description = "是否三遥联调")
    private Integer isThreeRemoteCommissioned;

    @Schema(description = "三遥联调报告")
    private Integer threeRemoteCommissionReport;

    @Schema(description = "是否晨操")
    private Integer isMorningExercise;

    @Schema(description = "联调时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] commissioningTime;

    @Schema(description = "编号")
    private String serialNumber;

    @Schema(description = "IP地址")
    private String ipAddress;

    @Schema(description = "通道编号")
    private String channelNumber;

    @Schema(description = "厂家信息")
    private String manufacturerInfo;

    @Schema(description = "MAC地址")
    private String macAddress;

    @Schema(description = "DTU铭牌ID号", example = "14803")
    private String dtuNameplateId;

    @Schema(description = "DTU项目")
    private String dtuProject;

    @Schema(description = "存在问题")
    private String existingProblems;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}