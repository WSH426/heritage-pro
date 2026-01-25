package org.aysf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@TableName("resource") // 指定真实表名
public class ResourceEntity {

    @Schema(description = "资源ID（主键）")
    private Long resourceId;

    @Schema(description = "上传用户ID（外键，引用 users.user_id）")
    @TableField("user_id")
    private String userId;

    @Schema(description = "关联非遗项目ID（外键，引用 heritage.heritage_id）")
    @TableField("heritage_id")
    private Long heritageId;

    @Schema(description = "资源名称")
    @TableField("resource_name")
    private String resourceName;

    @Schema(description = "资源类型（如：视频、图片、音频等）")
    @TableField("resource_type")
    private String resourceType;

    @Schema(description = "文件扩展名")
    @TableField("file_extension")
    private String fileExtension;

    @Schema(description = "文件大小（字节）")
    @TableField("file_size")
    private Long fileSize;

    @Schema(description = "CDN访问地址")
    @TableField("cdn_url")
    private String cdnUrl;

    @Schema(description = "本地存储路径")
    @TableField("local_path")
    private String localPath;

    @Schema(description = "资源描述")
    private String description;

    @Schema(description = "审核状态（0: 待审核, 1: 审核通过, 2: 审核不通过）")
    @TableField("audit_status")
    private Integer auditStatus;

    @Schema(description = "共享状态（0: 不共享, 1: 共享）")
    @TableField("share_status")
    private Integer shareStatus;

    @Schema(description = "浏览次数")
    @TableField("view_count")
    private Integer viewCount;

    @Schema(description = "下载次数")
    @TableField("download_count")
    private Integer downloadCount;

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