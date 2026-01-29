package cn.iocoder.yudao.module.power.controller.admin.dtu.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 配网设备DTU信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DtuRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3160")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "所属馈线名称", example = "李四")
    @ExcelProperty("所属馈线名称")
    private String belongingLineName;

    @Schema(description = "属地所", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("属地所")
    private String jurisdictionStation;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("设备名称")
    private String name;

    @Schema(description = "是否可以遥控", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否可以遥控")
    private Integer isRemoteControllable;

    @Schema(description = "是否落位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否落位")
    private Integer isPositioned;

    @Schema(description = "主站建库", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("主站建库")
    private Integer isMainStationStored;

    @Schema(description = "证书是否导入", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("证书是否导入")
    private Integer isCertificateImported;

    @Schema(description = "是否上线", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否上线")
    private Integer isOnline;

    @Schema(description = "动态数据", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("动态数据")
    private Integer dynamicData;

    @Schema(description = "点表是否已统一", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("点表是否已统一")
    private Integer isPointTableUnified;

    @Schema(description = "是否二遥联调", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否二遥联调")
    private Integer isTwoRemoteCommissioned;

    @Schema(description = "是否三遥联调", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否三遥联调")
    private Integer isThreeRemoteCommissioned;

    @Schema(description = "三遥联调报告", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("三遥联调报告")
    private Integer threeRemoteCommissionReport;

    @Schema(description = "是否晨操", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否晨操")
    private Integer isMorningExercise;

    @Schema(description = "联调时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("联调时间")
    private LocalDateTime commissioningTime;

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("编号")
    private String serialNumber;

    @Schema(description = "IP地址")
    @ExcelProperty("IP地址")
    private String ipAddress;

    @Schema(description = "通道编号")
    @ExcelProperty("通道编号")
    private String channelNumber;

    @Schema(description = "厂家信息")
    @ExcelProperty("厂家信息")
    private String manufacturerInfo;

    @Schema(description = "MAC地址")
    @ExcelProperty("MAC地址")
    private String macAddress;

    @Schema(description = "DTU铭牌ID号", example = "14803")
    @ExcelProperty("DTU铭牌ID号")
    private String dtuNameplateId;

    @Schema(description = "DTU项目")
    @ExcelProperty("DTU项目")
    private String dtuProject;

    @Schema(description = "存在问题")
    @ExcelProperty("存在问题")
    private String existingProblems;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}