package com.hbsd._3dsy.t.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_log")
@ApiModel(value="Log对象", description="")
public class Log extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String ip;

    private String name;

    private String username;

    private Integer costTime;

    private String ipInfo;

    private Integer logType;

    private String requestParam;

    private String requestType;

    private String requestUrl;


}
