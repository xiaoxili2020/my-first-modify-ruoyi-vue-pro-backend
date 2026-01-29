package cn.iocoder.yudao.module.power.controller.admin.substation.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 变电站信息分页 Request VO")
@Data
public class SubstationPageReqVO extends PageParam {

    @Schema(description = "ID", example = "25832")
    private Integer id;

    @Schema(description = "变电站名称", example = "张三")
    private String substationName;

    @Schema(description = "电压等级(kV)")
    private String voltageLevelKv;

    @Schema(description = "是否直采直控")
    private Integer isDirectControl;

    @Schema(description = "线路数目", example = "13315")
    private String lineCount;

    @Schema(description = "遥控情况", example = "2")
    private String remoteControlStatus;

    @Schema(description = "FA投入线路数目", example = "27133")
    private String faOnlineLineCount;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}