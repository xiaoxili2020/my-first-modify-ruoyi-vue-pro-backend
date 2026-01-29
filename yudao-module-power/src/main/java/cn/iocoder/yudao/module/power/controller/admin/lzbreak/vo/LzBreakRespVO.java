package cn.iocoder.yudao.module.power.controller.admin.lzbreak.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 馈线量子开关信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LzBreakRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1281")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "所属变电站名称", example = "芋艿")
    @ExcelProperty("所属变电站名称")
    private String belongingSubstationName;

    @Schema(description = "所属线路名称", example = "张三")
    @ExcelProperty("所属线路名称")
    private String belongingLineName;

    @Schema(description = "终端名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("终端名称")
    private String terminalName;

    @Schema(description = "属地所", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("属地所")
    private String jurisdictionStation;

    @Schema(description = "主站建库", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("主站建库")
    private Integer isMainStationStored;

    @Schema(description = "是否联调", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否联调")
    private Integer isCommissioned;

    @Schema(description = "联调时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("联调时间")
    private LocalDateTime commissioningTime;

    @Schema(description = "是否上线", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否上线")
    private Integer isOnline;

    @Schema(description = "是否转发", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否转发")
    private Integer isForwarded;

    @Schema(description = "是否晨操", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否晨操")
    private Integer isMorningExercise;

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("编号")
    private String serialNumber;

    @Schema(description = "IP地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("IP地址")
    private String ipAddress;

    @Schema(description = "通道编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("通道编号")
    private Integer channelNumber;

    @Schema(description = "开关编号")
    @ExcelProperty("开关编号")
    private String switchNumber;

    @Schema(description = "证书编号")
    @ExcelProperty("证书编号")
    private String certificateNumber;

    @Schema(description = "设备条码")
    @ExcelProperty("设备条码")
    private String equipmentBarcode;

    @Schema(description = "是否安装", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否安装")
    private Integer isInstalled;

    @Schema(description = "安装时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("安装时间")
    private LocalDateTime installationTime;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "缺陷")
    @ExcelProperty("缺陷")
    private String defect;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}