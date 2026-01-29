package cn.iocoder.yudao.module.power.controller.admin.dtu.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 配网设备DTU信息新增/修改 Request VO")
@Data
public class DtuSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3160")
    private Integer id;

    @Schema(description = "所属馈线名称", example = "李四")
    private String belongingLineName;

    @Schema(description = "属地所", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "属地所不能为空")
    private String jurisdictionStation;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "设备名称不能为空")
    private String name;

    @Schema(description = "是否可以遥控", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否可以遥控不能为空")
    private Integer isRemoteControllable;

    @Schema(description = "是否落位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否落位不能为空")
    private Integer isPositioned;

    @Schema(description = "主站建库", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "主站建库不能为空")
    private Integer isMainStationStored;

    @Schema(description = "证书是否导入", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "证书是否导入不能为空")
    private Integer isCertificateImported;

    @Schema(description = "是否上线", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否上线不能为空")
    private Integer isOnline;

    @Schema(description = "动态数据", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "动态数据不能为空")
    private Integer dynamicData;

    @Schema(description = "点表是否已统一", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "点表是否已统一不能为空")
    private Integer isPointTableUnified;

    @Schema(description = "是否二遥联调", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否二遥联调不能为空")
    private Integer isTwoRemoteCommissioned;

    @Schema(description = "是否三遥联调", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否三遥联调不能为空")
    private Integer isThreeRemoteCommissioned;

    @Schema(description = "三遥联调报告", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "三遥联调报告不能为空")
    private Integer threeRemoteCommissionReport;

    @Schema(description = "是否晨操", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否晨操不能为空")
    private Integer isMorningExercise;

    @Schema(description = "联调时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "联调时间不能为空")
    private LocalDateTime commissioningTime;

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "编号不能为空")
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

}