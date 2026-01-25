package org.aysf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@TableName("heritage") // 指定真实表名
public class HeritageEntity {

    @Schema(description = "非遗项目ID（主键）")
    private Long heritageId;

    @Schema(description = "非遗项目名称")
    @TableField("heritage_name")
    private String heritageName;

    @Schema(description = "非遗类型（如：传统戏剧、传统美术等）")
    @TableField("heritage_type")
    private String heritageType;

    @Schema(description = "项目描述")
    private String description;

    @Schema(description = "所属省份")
    private String province;

    @Schema(description = "所属城市")
    private String city;

    @Schema(description = "所属区县")
    private String district;

    @Schema(description = "状态（0: 禁用, 1: 启用）")
    private Integer status;

    @Schema(description = "创建时间")
    @TableField("create_time")
    private Date createTime;

    @Schema(description = "更新时间")
    @TableField("update_time")
    private Date updateTime;

    @Schema(description = "删除标记（0: 未删除, 1: 已删除）")
    @TableField("is_delete")
    private Integer isDelete;
}