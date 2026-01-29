package cn.iocoder.yudao.module.power.dal.dataobject.lzbreak;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 馈线量子开关信息 DO
 *
 * @author 肖忠坚
 */
@TableName("power_lz_break")
@KeySequence("power_lz_break_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LzBreakDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Integer id;
    /**
     * 所属变电站名称
     */
    private String belongingSubstationName;
    /**
     * 所属线路名称
     */
    private String belongingLineName;
    /**
     * 终端名称
     */
    private String terminalName;
    /**
     * 属地所
     */
    private String jurisdictionStation;
    /**
     * 主站建库
     */
    private Integer isMainStationStored;
    /**
     * 是否联调
     */
    private Integer isCommissioned;
    /**
     * 联调时间
     */
    private LocalDateTime commissioningTime;
    /**
     * 是否上线
     */
    private Integer isOnline;
    /**
     * 是否转发
     */
    private Integer isForwarded;
    /**
     * 是否晨操
     */
    private Integer isMorningExercise;
    /**
     * 编号
     */
    private String serialNumber;
    /**
     * IP地址
     */
    private String ipAddress;
    /**
     * 通道编号
     */
    private Integer channelNumber;
    /**
     * 开关编号
     */
    private String switchNumber;
    /**
     * 证书编号
     */
    private String certificateNumber;
    /**
     * 设备条码
     */
    private String equipmentBarcode;
    /**
     * 是否安装
     */
    private Integer isInstalled;
    /**
     * 安装时间
     */
    private LocalDateTime installationTime;
    /**
     * 备注
     */
    private String remark;
    /**
     * 缺陷
     */
    private String defect;


}