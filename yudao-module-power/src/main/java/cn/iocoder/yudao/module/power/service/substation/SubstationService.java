package cn.iocoder.yudao.module.power.service.substation;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.power.controller.admin.substation.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.substation.SubstationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 变电站信息 Service 接口
 *
 * @author 肖忠坚
 */
public interface SubstationService {

    /**
     * 创建变电站信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSubstation(@Valid SubstationSaveReqVO createReqVO);

    /**
     * 更新变电站信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSubstation(@Valid SubstationSaveReqVO updateReqVO);

    /**
     * 删除变电站信息
     *
     * @param id 编号
     */
    void deleteSubstation(Integer id);

    /**
    * 批量删除变电站信息
    *
    * @param ids 编号
    */
    void deleteSubstationListByIds(List<Integer> ids);

    /**
     * 获得变电站信息
     *
     * @param id 编号
     * @return 变电站信息
     */
    SubstationDO getSubstation(Integer id);

    /**
     * 获得变电站信息分页
     *
     * @param pageReqVO 分页查询
     * @return 变电站信息分页
     */
    PageResult<SubstationDO> getSubstationPage(SubstationPageReqVO pageReqVO);

}