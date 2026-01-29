package cn.iocoder.yudao.module.power.controller.admin.substation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 变电站信息新增/修改 Request VO")
@Data
public class SubstationSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25832")
    private Integer id;

    @Schema(description = "变电站名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "变电站名称不能为空")
    private String substationName;

    @Schema(description = "电压等级(kV)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "电压等级(kV)不能为空")
    private String voltageLevelKv;

    @Schema(description = "是否直采直控", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否直采直控不能为空")
    private Integer isDirectControl;

    @Schema(description = "线路数目", requiredMode = Schema.RequiredMode.REQUIRED, example = "13315")
    @NotEmpty(message = "线路数目不能为空")
    private String lineCount;

    @Schema(description = "遥控情况", example = "2")
    private String remoteControlStatus;

    @Schema(description = "FA投入线路数目", requiredMode = Schema.RequiredMode.REQUIRED, example = "27133")
    @NotEmpty(message = "FA投入线路数目不能为空")
    private String faOnlineLineCount;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}