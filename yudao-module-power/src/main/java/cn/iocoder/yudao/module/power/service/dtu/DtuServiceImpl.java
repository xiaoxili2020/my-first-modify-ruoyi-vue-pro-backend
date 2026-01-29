package cn.iocoder.yudao.module.power.service.dtu;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.power.controller.admin.dtu.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.dtu.DtuDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.power.dal.mysql.dtu.DtuMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.power.enums.ErrorCodeConstants.*;

/**
 * 配网设备DTU信息 Service 实现类
 *
 * @author 肖忠坚
 */
@Service
@Validated
public class DtuServiceImpl implements DtuService {

    @Resource
    private DtuMapper dtuMapper;

    @Override
    public Integer createDtu(DtuSaveReqVO createReqVO) {
        // 插入
        DtuDO dtu = BeanUtils.toBean(createReqVO, DtuDO.class);
        dtuMapper.insert(dtu);

        // 返回
        return dtu.getId();
    }

    @Override
    public void updateDtu(DtuSaveReqVO updateReqVO) {
        // 校验存在
        validateDtuExists(updateReqVO.getId());
        // 更新
        DtuDO updateObj = BeanUtils.toBean(updateReqVO, DtuDO.class);
        dtuMapper.updateById(updateObj);
    }

    @Override
    public void deleteDtu(Integer id) {
        // 校验存在
        validateDtuExists(id);
        // 删除
        dtuMapper.deleteById(id);
    }

    @Override
        public void deleteDtuListByIds(List<Integer> ids) {
        // 删除
        dtuMapper.deleteByIds(ids);
        }


    private void validateDtuExists(Integer id) {
        if (dtuMapper.selectById(id) == null) {
            throw exception(DTU_NOT_EXISTS);
        }
    }

    @Override
    public DtuDO getDtu(Integer id) {
        return dtuMapper.selectById(id);
    }

    @Override
    public PageResult<DtuDO> getDtuPage(DtuPageReqVO pageReqVO) {
        return dtuMapper.selectPage(pageReqVO);
    }

}