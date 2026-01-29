package cn.iocoder.yudao.module.power.controller.admin.lzbreak.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 馈线量子开关信息分页 Request VO")
@Data
public class LzBreakPageReqVO extends PageParam {

    @Schema(description = "ID", example = "1281")
    private Integer id;

    @Schema(description = "所属变电站名称", example = "芋艿")
    private String belongingSubstationName;

    @Schema(description = "所属线路名称", example = "张三")
    private String belongingLineName;

    @Schema(description = "终端名称", example = "赵六")
    private String terminalName;

    @Schema(description = "属地所")
    private String jurisdictionStation;

    @Schema(description = "主站建库")
    private Integer isMainStationStored;

    @Schema(description = "是否联调")
    private Integer isCommissioned;

    @Schema(description = "联调时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] commissioningTime;

    @Schema(description = "是否上线")
    private Integer isOnline;

    @Schema(description = "是否转发")
    private Integer isForwarded;

    @Schema(description = "是否晨操")
    private Integer isMorningExercise;

    @Schema(description = "编号")
    private String serialNumber;

    @Schema(description = "IP地址")
    private String ipAddress;

    @Schema(description = "通道编号")
    private Integer channelNumber;

    @Schema(description = "开关编号")
    private String switchNumber;

    @Schema(description = "证书编号")
    private String certificateNumber;

    @Schema(description = "设备条码")
    private String equipmentBarcode;

    @Schema(description = "是否安装")
    private Integer isInstalled;

    @Schema(description = "安装时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] installationTime;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "缺陷")
    private String defect;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}