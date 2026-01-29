package cn.iocoder.yudao.module.power.service.lzbreak;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.power.controller.admin.lzbreak.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.lzbreak.LzBreakDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 馈线量子开关信息 Service 接口
 *
 * @author 肖忠坚
 */
public interface LzBreakService {

    /**
     * 创建馈线量子开关信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createLzBreak(@Valid LzBreakSaveReqVO createReqVO);

    /**
     * 更新馈线量子开关信息
     *
     * @param updateReqVO 更新信息
     */
    void updateLzBreak(@Valid LzBreakSaveReqVO updateReqVO);

    /**
     * 删除馈线量子开关信息
     *
     * @param id 编号
     */
    void deleteLzBreak(Integer id);

    /**
    * 批量删除馈线量子开关信息
    *
    * @param ids 编号
    */
    void deleteLzBreakListByIds(List<Integer> ids);

    /**
     * 获得馈线量子开关信息
     *
     * @param id 编号
     * @return 馈线量子开关信息
     */
    LzBreakDO getLzBreak(Integer id);

    /**
     * 获得馈线量子开关信息分页
     *
     * @param pageReqVO 分页查询
     * @return 馈线量子开关信息分页
     */
    PageResult<LzBreakDO> getLzBreakPage(LzBreakPageReqVO pageReqVO);

}