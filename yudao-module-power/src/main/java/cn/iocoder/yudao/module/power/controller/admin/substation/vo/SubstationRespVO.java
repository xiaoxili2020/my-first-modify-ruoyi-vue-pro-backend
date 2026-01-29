package cn.iocoder.yudao.module.power.controller.admin.substation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 变电站信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SubstationRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25832")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "变电站名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("变电站名称")
    private String substationName;

    @Schema(description = "电压等级(kV)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("电压等级(kV)")
    private String voltageLevelKv;

    @Schema(description = "是否直采直控", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否直采直控", converter = DictConvert.class)
    @DictFormat("commissioning_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer isDirectControl;

    @Schema(description = "线路数目", requiredMode = Schema.RequiredMode.REQUIRED, example = "13315")
    @ExcelProperty("线路数目")
    private String lineCount;

    @Schema(description = "遥控情况", example = "2")
    @ExcelProperty("遥控情况")
    private String remoteControlStatus;

    @Schema(description = "FA投入线路数目", requiredMode = Schema.RequiredMode.REQUIRED, example = "27133")
    @ExcelProperty("FA投入线路数目")
    private String faOnlineLineCount;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}