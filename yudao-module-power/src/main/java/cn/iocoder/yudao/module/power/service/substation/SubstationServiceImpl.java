package cn.iocoder.yudao.module.power.service.substation;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.power.controller.admin.substation.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.substation.SubstationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.power.dal.mysql.substation.SubstationMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.power.enums.ErrorCodeConstants.*;

/**
 * 变电站信息 Service 实现类
 *
 * @author 肖忠坚
 */
@Service
@Validated
public class SubstationServiceImpl implements SubstationService {

    @Resource
    private SubstationMapper substationMapper;

    @Override
    public Integer createSubstation(SubstationSaveReqVO createReqVO) {
        // 插入
        SubstationDO substation = BeanUtils.toBean(createReqVO, SubstationDO.class);
        substationMapper.insert(substation);

        // 返回
        return substation.getId();
    }

    @Override
    public void updateSubstation(SubstationSaveReqVO updateReqVO) {
        // 校验存在
        validateSubstationExists(updateReqVO.getId());
        // 更新
        SubstationDO updateObj = BeanUtils.toBean(updateReqVO, SubstationDO.class);
        substationMapper.updateById(updateObj);
    }

    @Override
    public void deleteSubstation(Integer id) {
        // 校验存在
        validateSubstationExists(id);
        // 删除
        substationMapper.deleteById(id);
    }

    @Override
        public void deleteSubstationListByIds(List<Integer> ids) {
        // 删除
        substationMapper.deleteByIds(ids);
        }


    private void validateSubstationExists(Integer id) {
        if (substationMapper.selectById(id) == null) {
            throw exception(SUBSTATION_NOT_EXISTS);
        }
    }

    @Override
    public SubstationDO getSubstation(Integer id) {
        return substationMapper.selectById(id);
    }

    @Override
    public PageResult<SubstationDO> getSubstationPage(SubstationPageReqVO pageReqVO) {
        return substationMapper.selectPage(pageReqVO);
    }

}