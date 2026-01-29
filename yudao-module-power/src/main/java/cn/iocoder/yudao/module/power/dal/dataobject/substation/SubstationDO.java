package cn.iocoder.yudao.module.power.dal.dataobject.substation;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 变电站信息 DO
 *
 * @author 肖忠坚
 */
@TableName("power_substation")
@KeySequence("power_substation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubstationDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Integer id;
    /**
     * 变电站名称
     */
    private String substationName;
    /**
     * 电压等级(kV)
     */
    private String voltageLevelKv;
    /**
     * 是否直采直控
     *
     * 枚举 {@link TODO commissioning_status 对应的类}
     */
    private Integer isDirectControl;
    /**
     * 线路数目
     */
    private String lineCount;
    /**
     * 遥控情况
     */
    private String remoteControlStatus;
    /**
     * FA投入线路数目
     */
    private String faOnlineLineCount;
    /**
     * 备注
     */
    private String remark;


}