package cn.iocoder.yudao.module.power.dal.dataobject.feeder;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 配网馈线信息 DO
 *
 * @author 肖忠坚
 */
@TableName("power_feeder")
@KeySequence("power_feeder_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeederDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Integer id;
    /**
     * 起始变电站名称
     */
    private String startSubstationName;
    /**
     * 线路名称
     */
    private String lineName;
    /**
     * 维护班组
     */
    private String maintenanceTeam;
    /**
     * 运行状态
     */
    private String operationStatus;
    /**
     * 是否投入过全自动FA
     *
     * 枚举 {@link TODO commissioning_status 对应的类}
     */
    private Integer isFullAutoFa;
    /**
     * 是否投入过半自动FA
     *
     * 枚举 {@link TODO commissioning_status 对应的类}
     */
    private Integer isSemiAutoFa;
    /**
     * FA仿真联络线路
     */
    private String faSimulationLinkLine;
    /**
     * 架设方式
     */
    private String erectionMethod;
    /**
     * 杆塔数量
     */
    private String poleTowerCount;
    /**
     * 未投运原因
     */
    private String nonOperationReason;
    /**
     * 是否有效覆盖
     *
     * 枚举 {@link TODO commissioning_status 对应的类}
     */
    private Integer isEffectiveCoverage;
    /**
     * 有效覆盖时间
     */
    private LocalDateTime effectiveCoverageTime;
    /**
     * FA投运时间
     *
     * 枚举 {@link TODO commissioning_status 对应的类}
     */
    private LocalDateTime faCommissioningTime;
    /**
     * 是否晨操
     */
    private Integer isMorningExercise;


}