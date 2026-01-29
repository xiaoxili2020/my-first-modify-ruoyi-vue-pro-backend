package cn.iocoder.yudao.module.power.dal.mysql.lzbreak;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.power.dal.dataobject.lzbreak.LzBreakDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.power.controller.admin.lzbreak.vo.*;

/**
 * 馈线量子开关信息 Mapper
 *
 * @author 肖忠坚
 */
@Mapper
public interface LzBreakMapper extends BaseMapperX<LzBreakDO> {

    default PageResult<LzBreakDO> selectPage(LzBreakPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LzBreakDO>()
                .eqIfPresent(LzBreakDO::getId, reqVO.getId())
                .likeIfPresent(LzBreakDO::getBelongingSubstationName, reqVO.getBelongingSubstationName())
                .likeIfPresent(LzBreakDO::getBelongingLineName, reqVO.getBelongingLineName())
                .likeIfPresent(LzBreakDO::getTerminalName, reqVO.getTerminalName())
                .eqIfPresent(LzBreakDO::getJurisdictionStation, reqVO.getJurisdictionStation())
                .eqIfPresent(LzBreakDO::getIsMainStationStored, reqVO.getIsMainStationStored())
                .eqIfPresent(LzBreakDO::getIsCommissioned, reqVO.getIsCommissioned())
                .betweenIfPresent(LzBreakDO::getCommissioningTime, reqVO.getCommissioningTime())
                .eqIfPresent(LzBreakDO::getIsOnline, reqVO.getIsOnline())
                .eqIfPresent(LzBreakDO::getIsForwarded, reqVO.getIsForwarded())
                .eqIfPresent(LzBreakDO::getIsMorningExercise, reqVO.getIsMorningExercise())
                .likeIfPresent(LzBreakDO::getSerialNumber, reqVO.getSerialNumber())
                .eqIfPresent(LzBreakDO::getIpAddress, reqVO.getIpAddress())
                .eqIfPresent(LzBreakDO::getChannelNumber, reqVO.getChannelNumber())
                .eqIfPresent(LzBreakDO::getSwitchNumber, reqVO.getSwitchNumber())
                .eqIfPresent(LzBreakDO::getCertificateNumber, reqVO.getCertificateNumber())
                .eqIfPresent(LzBreakDO::getEquipmentBarcode, reqVO.getEquipmentBarcode())
                .eqIfPresent(LzBreakDO::getIsInstalled, reqVO.getIsInstalled())
                .betweenIfPresent(LzBreakDO::getInstallationTime, reqVO.getInstallationTime())
                .eqIfPresent(LzBreakDO::getRemark, reqVO.getRemark())
                .eqIfPresent(LzBreakDO::getDefect, reqVO.getDefect())
                .betweenIfPresent(LzBreakDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LzBreakDO::getId));
    }

}