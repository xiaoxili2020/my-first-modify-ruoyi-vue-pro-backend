package cn.iocoder.yudao.module.power.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * System 错误码枚举类
 *
 * system 系统，使用 1-002-000-000 段
 */
public interface ErrorCodeConstants {


    // ========== 配网设备DTU信息 1-012-000-000 ==========
    ErrorCode DTU_NOT_EXISTS = new ErrorCode(1-012-000-000, "配网设备DTU信息不存在");
    ErrorCode FEEDER_NOT_EXISTS = new ErrorCode(1-013-000-000, "配网设备DTU信息不存在");
    ErrorCode SUBSTATION_NOT_EXISTS = new ErrorCode(1-014-000-000, "配网设备DTU信息不存在");
    ErrorCode LZ_BREAK_NOT_EXISTS = new ErrorCode(1-015-000-000, "配网设备DTU信息不存在");

}
