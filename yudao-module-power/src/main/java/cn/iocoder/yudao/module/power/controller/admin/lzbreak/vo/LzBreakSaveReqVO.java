package cn.iocoder.yudao.module.power.controller.admin.lzbreak.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 馈线量子开关信息新增/修改 Request VO")
@Data
public class LzBreakSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1281")
    private Integer id;

    @Schema(description = "所属变电站名称", example = "芋艿")
    private String belongingSubstationName;

    @Schema(description = "所属线路名称", example = "张三")
    private String belongingLineName;

    @Schema(description = "终端名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "终端名称不能为空")
    private String terminalName;

    @Schema(description = "属地所", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "属地所不能为空")
    private String jurisdictionStation;

    @Schema(description = "主站建库", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "主站建库不能为空")
    private Integer isMainStationStored;

    @Schema(description = "是否联调", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否联调不能为空")
    private Integer isCommissioned;

    @Schema(description = "联调时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "联调时间不能为空")
    private LocalDateTime commissioningTime;

    @Schema(description = "是否上线", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否上线不能为空")
    private Integer isOnline;

    @Schema(description = "是否转发", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否转发不能为空")
    private Integer isForwarded;

    @Schema(description = "是否晨操", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否晨操不能为空")
    private Integer isMorningExercise;

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "编号不能为空")
    private String serialNumber;

    @Schema(description = "IP地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "IP地址不能为空")
    private String ipAddress;

    @Schema(description = "通道编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "通道编号不能为空")
    private Integer channelNumber;

    @Schema(description = "开关编号")
    private String switchNumber;

    @Schema(description = "证书编号")
    private String certificateNumber;

    @Schema(description = "设备条码")
    private String equipmentBarcode;

    @Schema(description = "是否安装", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否安装不能为空")
    private Integer isInstalled;

    @Schema(description = "安装时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "安装时间不能为空")
    private LocalDateTime installationTime;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "缺陷")
    private String defect;

}