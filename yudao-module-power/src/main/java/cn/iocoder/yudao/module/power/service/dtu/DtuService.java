package cn.iocoder.yudao.module.power.service.dtu;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.power.controller.admin.dtu.vo.*;
import cn.iocoder.yudao.module.power.dal.dataobject.dtu.DtuDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 配网设备DTU信息 Service 接口
 *
 * @author 肖忠坚
 */
public interface DtuService {

    /**
     * 创建配网设备DTU信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDtu(@Valid DtuSaveReqVO createReqVO);

    /**
     * 更新配网设备DTU信息
     *
     * @param updateReqVO 更新信息
     */
    void updateDtu(@Valid DtuSaveReqVO updateReqVO);

    /**
     * 删除配网设备DTU信息
     *
     * @param id 编号
     */
    void deleteDtu(Integer id);

    /**
    * 批量删除配网设备DTU信息
    *
    * @param ids 编号
    */
    void deleteDtuListByIds(List<Integer> ids);

    /**
     * 获得配网设备DTU信息
     *
     * @param id 编号
     * @return 配网设备DTU信息
     */
    DtuDO getDtu(Integer id);

    /**
     * 获得配网设备DTU信息分页
     *
     * @param pageReqVO 分页查询
     * @return 配网设备DTU信息分页
     */
    PageResult<DtuDO> getDtuPage(DtuPageReqVO pageReqVO);

}