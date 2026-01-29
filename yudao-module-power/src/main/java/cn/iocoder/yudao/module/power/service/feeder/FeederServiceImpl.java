package cn.iocoder.yudao.module.power.service.feeder;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.power.controller.admin.feeder.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.feeder.FeederDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.power.dal.mysql.feeder.FeederMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.power.enums.ErrorCodeConstants.*;

/**
 * 配网馈线信息 Service 实现类
 *
 * @author 肖忠坚
 */
@Service
@Validated
public class FeederServiceImpl implements FeederService {

    @Resource
    private FeederMapper feederMapper;

    @Override
    public Integer createFeeder(FeederSaveReqVO createReqVO) {
        // 插入
        FeederDO feeder = BeanUtils.toBean(createReqVO, FeederDO.class);
        feederMapper.insert(feeder);

        // 返回
        return feeder.getId();
    }

    @Override
    public void updateFeeder(FeederSaveReqVO updateReqVO) {
        // 校验存在
        validateFeederExists(updateReqVO.getId());
        // 更新
        FeederDO updateObj = BeanUtils.toBean(updateReqVO, FeederDO.class);
        feederMapper.updateById(updateObj);
    }

    @Override
    public void deleteFeeder(Integer id) {
        // 校验存在
        validateFeederExists(id);
        // 删除
        feederMapper.deleteById(id);
    }

    @Override
        public void deleteFeederListByIds(List<Integer> ids) {
        // 删除
        feederMapper.deleteByIds(ids);
        }


    private void validateFeederExists(Integer id) {
        if (feederMapper.selectById(id) == null) {
            throw exception(FEEDER_NOT_EXISTS);
        }
    }

    @Override
    public FeederDO getFeeder(Integer id) {
        return feederMapper.selectById(id);
    }

    @Override
    public PageResult<FeederDO> getFeederPage(FeederPageReqVO pageReqVO) {
        return feederMapper.selectPage(pageReqVO);
    }

}