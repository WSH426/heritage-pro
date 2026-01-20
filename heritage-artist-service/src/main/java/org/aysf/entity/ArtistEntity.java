package org.aysf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@TableName("heritage_artist") // 指定真实表名
public class ArtistEntity {

    @Schema(description = "传承人ID（主键）")
    private Long artistId;

    @Schema(description = "关联用户ID（外键，引用 users.user_id）")
    @TableField("user_id")
    private String userId;

    @Schema(description = "关联非遗项目ID（外键，引用 t_heritage.heritage_id）")
    @TableField("heritage_id")
    private Long heritageId;

    @Schema(description = "传承人姓名")
    @TableField("artist_name")
    private String artistName;

    @Schema(description = "传承人简介")
    private String introduction;

    @Schema(description = "证书编号")
    @TableField("certificate_no")
    private String certificateNo;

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