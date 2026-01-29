package cn.iocoder.yudao.module.power.dal.mysql.dtu;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.power.dal.dataobject.dtu.DtuDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.power.controller.admin.dtu.vo.*;

/**
 * 配网设备DTU信息 Mapper
 *
 * @author 肖忠坚
 */
@Mapper
public interface DtuMapper extends BaseMapperX<DtuDO> {

    default PageResult<DtuDO> selectPage(DtuPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DtuDO>()
                .eqIfPresent(DtuDO::getId, reqVO.getId())
                .likeIfPresent(DtuDO::getBelongingLineName, reqVO.getBelongingLineName())
                .eqIfPresent(DtuDO::getJurisdictionStation, reqVO.getJurisdictionStation())
                .likeIfPresent(DtuDO::getName, reqVO.getName())
                .eqIfPresent(DtuDO::getIsRemoteControllable, reqVO.getIsRemoteControllable())
                .eqIfPresent(DtuDO::getIsPositioned, reqVO.getIsPositioned())
                .eqIfPresent(DtuDO::getIsMainStationStored, reqVO.getIsMainStationStored())
                .eqIfPresent(DtuDO::getIsCertificateImported, reqVO.getIsCertificateImported())
                .eqIfPresent(DtuDO::getIsOnline, reqVO.getIsOnline())
                .eqIfPresent(DtuDO::getDynamicData, reqVO.getDynamicData())
                .eqIfPresent(DtuDO::getIsPointTableUnified, reqVO.getIsPointTableUnified())
                .eqIfPresent(DtuDO::getIsTwoRemoteCommissioned, reqVO.getIsTwoRemoteCommissioned())
                .eqIfPresent(DtuDO::getIsThreeRemoteCommissioned, reqVO.getIsThreeRemoteCommissioned())
                .eqIfPresent(DtuDO::getThreeRemoteCommissionReport, reqVO.getThreeRemoteCommissionReport())
                .eqIfPresent(DtuDO::getIsMorningExercise, reqVO.getIsMorningExercise())
                .betweenIfPresent(DtuDO::getCommissioningTime, reqVO.getCommissioningTime())
                .likeIfPresent(DtuDO::getSerialNumber, reqVO.getSerialNumber())
                .eqIfPresent(DtuDO::getIpAddress, reqVO.getIpAddress())
                .eqIfPresent(DtuDO::getChannelNumber, reqVO.getChannelNumber())
                .eqIfPresent(DtuDO::getManufacturerInfo, reqVO.getManufacturerInfo())
                .eqIfPresent(DtuDO::getMacAddress, reqVO.getMacAddress())
                .eqIfPresent(DtuDO::getDtuNameplateId, reqVO.getDtuNameplateId())
                .eqIfPresent(DtuDO::getDtuProject, reqVO.getDtuProject())
                .eqIfPresent(DtuDO::getExistingProblems, reqVO.getExistingProblems())
                .betweenIfPresent(DtuDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DtuDO::getId));
    }

}