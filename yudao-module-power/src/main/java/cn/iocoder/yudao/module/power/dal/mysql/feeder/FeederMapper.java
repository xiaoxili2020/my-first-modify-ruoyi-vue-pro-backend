package cn.iocoder.yudao.module.power.dal.mysql.feeder;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.power.dal.dataobject.feeder.FeederDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.power.controller.admin.feeder.vo.*;

/**
 * 配网馈线信息 Mapper
 *
 * @author 肖忠坚
 */
@Mapper
public interface FeederMapper extends BaseMapperX<FeederDO> {

    default PageResult<FeederDO> selectPage(FeederPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FeederDO>()
                .eqIfPresent(FeederDO::getId, reqVO.getId())
                .likeIfPresent(FeederDO::getStartSubstationName, reqVO.getStartSubstationName())
                .likeIfPresent(FeederDO::getLineName, reqVO.getLineName())
                .likeIfPresent(FeederDO::getMaintenanceTeam, reqVO.getMaintenanceTeam())
                .eqIfPresent(FeederDO::getOperationStatus, reqVO.getOperationStatus())
                .eqIfPresent(FeederDO::getIsFullAutoFa, reqVO.getIsFullAutoFa())
                .eqIfPresent(FeederDO::getIsSemiAutoFa, reqVO.getIsSemiAutoFa())
                .likeIfPresent(FeederDO::getFaSimulationLinkLine, reqVO.getFaSimulationLinkLine())
                .eqIfPresent(FeederDO::getErectionMethod, reqVO.getErectionMethod())
                .eqIfPresent(FeederDO::getPoleTowerCount, reqVO.getPoleTowerCount())
                .likeIfPresent(FeederDO::getNonOperationReason, reqVO.getNonOperationReason())
                .eqIfPresent(FeederDO::getIsEffectiveCoverage, reqVO.getIsEffectiveCoverage())
                .betweenIfPresent(FeederDO::getEffectiveCoverageTime, reqVO.getEffectiveCoverageTime())
                .betweenIfPresent(FeederDO::getFaCommissioningTime, reqVO.getFaCommissioningTime())
                .eqIfPresent(FeederDO::getIsMorningExercise, reqVO.getIsMorningExercise())
                .orderByDesc(FeederDO::getId));
    }

}