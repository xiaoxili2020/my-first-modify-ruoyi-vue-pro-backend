package cn.iocoder.yudao.module.power.dal.mysql.substation;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.power.dal.dataobject.substation.SubstationDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.power.controller.admin.substation.vo.*;

/**
 * 变电站信息 Mapper
 *
 * @author 肖忠坚
 */
@Mapper
public interface SubstationMapper extends BaseMapperX<SubstationDO> {

    default PageResult<SubstationDO> selectPage(SubstationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SubstationDO>()
                .eqIfPresent(SubstationDO::getId, reqVO.getId())
                .likeIfPresent(SubstationDO::getSubstationName, reqVO.getSubstationName())
                .eqIfPresent(SubstationDO::getVoltageLevelKv, reqVO.getVoltageLevelKv())
                .eqIfPresent(SubstationDO::getIsDirectControl, reqVO.getIsDirectControl())
                .eqIfPresent(SubstationDO::getLineCount, reqVO.getLineCount())
                .eqIfPresent(SubstationDO::getRemoteControlStatus, reqVO.getRemoteControlStatus())
                .eqIfPresent(SubstationDO::getFaOnlineLineCount, reqVO.getFaOnlineLineCount())
                .eqIfPresent(SubstationDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SubstationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SubstationDO::getId));
    }

}