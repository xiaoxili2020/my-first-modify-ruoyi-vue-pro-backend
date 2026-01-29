package cn.iocoder.yudao.module.power.service.feeder;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.power.controller.admin.feeder.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.feeder.FeederDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 配网馈线信息 Service 接口
 *
 * @author 肖忠坚
 */
public interface FeederService {

    /**
     * 创建配网馈线信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createFeeder(@Valid FeederSaveReqVO createReqVO);

    /**
     * 更新配网馈线信息
     *
     * @param updateReqVO 更新信息
     */
    void updateFeeder(@Valid FeederSaveReqVO updateReqVO);

    /**
     * 删除配网馈线信息
     *
     * @param id 编号
     */
    void deleteFeeder(Integer id);

    /**
    * 批量删除配网馈线信息
    *
    * @param ids 编号
    */
    void deleteFeederListByIds(List<Integer> ids);

    /**
     * 获得配网馈线信息
     *
     * @param id 编号
     * @return 配网馈线信息
     */
    FeederDO getFeeder(Integer id);

    /**
     * 获得配网馈线信息分页
     *
     * @param pageReqVO 分页查询
     * @return 配网馈线信息分页
     */
    PageResult<FeederDO> getFeederPage(FeederPageReqVO pageReqVO);

}