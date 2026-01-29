package cn.iocoder.yudao.module.power.service.lzbreak;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.power.controller.admin.lzbreak.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.lzbreak.LzBreakDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.power.dal.mysql.lzbreak.LzBreakMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.power.enums.ErrorCodeConstants.*;

/**
 * 馈线量子开关信息 Service 实现类
 *
 * @author 肖忠坚
 */
@Service
@Validated
public class LzBreakServiceImpl implements LzBreakService {

    @Resource
    private LzBreakMapper lzBreakMapper;

    @Override
    public Integer createLzBreak(LzBreakSaveReqVO createReqVO) {
        // 插入
        LzBreakDO lzBreak = BeanUtils.toBean(createReqVO, LzBreakDO.class);
        lzBreakMapper.insert(lzBreak);

        // 返回
        return lzBreak.getId();
    }

    @Override
    public void updateLzBreak(LzBreakSaveReqVO updateReqVO) {
        // 校验存在
        validateLzBreakExists(updateReqVO.getId());
        // 更新
        LzBreakDO updateObj = BeanUtils.toBean(updateReqVO, LzBreakDO.class);
        lzBreakMapper.updateById(updateObj);
    }

    @Override
    public void deleteLzBreak(Integer id) {
        // 校验存在
        validateLzBreakExists(id);
        // 删除
        lzBreakMapper.deleteById(id);
    }

    @Override
        public void deleteLzBreakListByIds(List<Integer> ids) {
        // 删除
        lzBreakMapper.deleteByIds(ids);
        }


    private void validateLzBreakExists(Integer id) {
        if (lzBreakMapper.selectById(id) == null) {
            throw exception(LZ_BREAK_NOT_EXISTS);
        }
    }

    @Override
    public LzBreakDO getLzBreak(Integer id) {
        return lzBreakMapper.selectById(id);
    }

    @Override
    public PageResult<LzBreakDO> getLzBreakPage(LzBreakPageReqVO pageReqVO) {
        return lzBreakMapper.selectPage(pageReqVO);
    }

}