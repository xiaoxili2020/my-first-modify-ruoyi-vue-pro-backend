package cn.iocoder.yudao.module.power.dal.dataobject.dtu;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 配网设备DTU信息 DO
 *
 * @author 肖忠坚
 */
@TableName("power_dtu")
@KeySequence("power_dtu_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DtuDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Integer id;
    /**
     * 所属馈线名称
     */
    private String belongingLineName;
    /**
     * 属地所
     */
    private String jurisdictionStation;
    /**
     * 设备名称
     */
    private String name;
    /**
     * 是否可以遥控
     */
    private Integer isRemoteControllable;
    /**
     * 是否落位
     */
    private Integer isPositioned;
    /**
     * 主站建库
     */
    private Integer isMainStationStored;
    /**
     * 证书是否导入
     */
    private Integer isCertificateImported;
    /**
     * 是否上线
     */
    private Integer isOnline;
    /**
     * 动态数据
     */
    private Integer dynamicData;
    /**
     * 点表是否已统一
     */
    private Integer isPointTableUnified;
    /**
     * 是否二遥联调
     */
    private Integer isTwoRemoteCommissioned;
    /**
     * 是否三遥联调
     */
    private Integer isThreeRemoteCommissioned;
    /**
     * 三遥联调报告
     */
    private Integer threeRemoteCommissionReport;
    /**
     * 是否晨操
     */
    private Integer isMorningExercise;
    /**
     * 联调时间
     */
    private LocalDateTime commissioningTime;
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
    private String channelNumber;
    /**
     * 厂家信息
     */
    private String manufacturerInfo;
    /**
     * MAC地址
     */
    private String macAddress;
    /**
     * DTU铭牌ID号
     */
    private String dtuNameplateId;
    /**
     * DTU项目
     */
    private String dtuProject;
    /**
     * 存在问题
     */
    private String existingProblems;


}