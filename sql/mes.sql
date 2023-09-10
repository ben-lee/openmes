-- ----------------------------
-- 1、计划管理-生产任务表
-- ----------------------------
drop table if exists mes_pm_task;
create table mes_pm_task (
    task_id                        bigint(20)      not null auto_increment    comment '任务ID',
    task_code                      varchar(64)     not null                   comment '任务编号',
    task_name                      varchar(255)    not null                   comment '任务名称',
    workorder_id                   bigint(20)      not null                   comment '生产工单ID',
    workorder_code                 varchar(64)     not null                   comment '生产工单编号',
    workorder_name                 varchar(255)    not null                   comment '工单名称',
    workstation_id                 bigint(20)      not null                   comment '工作站ID',
    workstation_code               varchar(64)     default '' not null        comment '工作站编号',
    workstation_name               varchar(255)    default '' not null        comment '工作站名称',
    process_id                     bigint(20)      not null                   comment '工序ID',
    process_code                   varchar(64)                                comment '工序编码',
    process_name                   varchar(255)                               comment '工序名称',
    item_id                        bigint(20)      not null                   comment '产品物料ID',
    item_code                      varchar(64)     default '' not null        comment '产品物料编码',
    item_name                      varchar(255)    default '' not null        comment '产品物料名称',
    specification                  varchar(500)                               comment '规格型号',
    unit_of_measure                varchar(64)     not null                   comment '单位',
    quantity                       double(14,2)    default 1 not null         comment '排产数量',
    quantity_produced              double(14,2)    default 0                  comment '已生产数量',
    quantity_quanlify              double(14,2)    default 0                  comment '合格品数量',
    quantity_unquanlify            double(14,2)    default 0                  comment '不良品数量',
    quantity_changed               double(14,2)    default 0                  comment '调整数量',
    client_id                      bigint(20)                                 comment '客户ID',
    client_code                    varchar(64)                                comment '客户编码',
    client_name                    varchar(255)                               comment '客户名称',
    client_nick                    varchar(255)                               comment '客户简称',
    start_time                     datetime        default CURRENT_TIMESTAMP  comment '开始生产时间',
    duration                       int(11)         default 1                  comment '生产时长',
    end_time                       datetime                                   comment '完成生产时间',
    color_code                     char(7)         default '#00AEF3'          comment '甘特图显示颜色',
    request_date                   datetime                                   comment '需求时间',
    status                         varchar(64)     default 'NORMARL'          comment '生产状态',
    remark                         varchar(500)    default ''                 comment '备注',
    create_by                      varchar(64)     default ''                 comment '创建者',
    create_time 	                 datetime                                   comment '创建时间',
    update_by                      varchar(64)     default ''                 comment '更新者',
    update_time                    datetime                                   comment '更新时间',
    primary key (task_id)
) engine=innodb auto_increment=200 comment = '生产任务表';

-- ----------------------------
-- 2、计划管理-生产工单表
-- ----------------------------
drop table if exists mes_pm_workorder;
create table mes_pm_workorder (
    workorder_id                bigint(20)      not null auto_increment    comment '工单ID',
    workorder_code              varchar(64)     not null                   comment '工单编码',
    workorder_name              varchar(255)    not null                   comment '工单名称',
    order_source                varchar(64)     not null                   comment '来源类型',
    source_code                 varchar(64)                                comment '来源单据',
    product_id                  bigint(20)      not null                   comment '产品ID',
    product_code                varchar(64)     default '' not null        comment '产品编号',
    product_name                varchar(255)    default '' not null        comment '产品名称',
    product_spc                 varchar(255)                               comment '规格型号',
    unit_of_measure             varchar(64)     not null                   comment '单位',
    quantity                    double(14,2)    default 0 not null         comment '生产数量',
    quantity_produced           double(14,2)    default 0                  comment '已生产数量',
    quantity_changed            double(14,2)    default 0                  comment '调整数量',
    quantity_scheduled          double(14,2)    default 0                  comment '已排产数量',
    client_id                   bigint(20)                                 comment '客户ID',
    client_code                 varchar(64)                                comment '客户编码',
    client_name                 varchar(255)                               comment '客户名称',
    batch_code                  varchar(64)                                comment '批次号',
    request_date                datetime        not null                   comment '需求日期',
    parent_id                   bigint(20)      default 0 not null         comment '父工单',
    ancestors                   varchar(500)    not null                   comment '所有父节点ID',
    status                      varchar(64)     default 'PREPARE'          comment '单据状态',
    remark                      varchar(500)    default ''                 comment '备注',
    create_by                   varchar(64)     default ''                 comment '创建者',
    create_time 	            datetime                                   comment '创建时间',
    update_by                   varchar(64)     default ''                 comment '更新者',
    update_time                 datetime                                   comment '更新时间',
    primary key (workorder_id)
) engine=innodb auto_increment=200  comment = '生产工单表';

-- ----------------------------
-- 3、物料产品分类表
-- ----------------------------
drop table if exists mes_md_item_type;
create table mes_md_item_type (
    item_type_id      bigint(20)      not null auto_increment    comment '产品物料类型ID',
    item_type_code    varchar(64)     not null                   comment '产品物料类型编码',
    item_type_name    varchar(255)    not null                   comment '产品物料类型名称',
    parent_type_id    bigint          default 0 not null         comment '父类型ID',
    ancestors         varchar(255)    not null                   comment '所有层级父节点',
    item_or_product   varchar(20)     not null                   comment '产品物料标识',
    order_num         int(11)         default 1                  comment '排列顺序',
    enable_flag       char(1)         default 'Y' not null       comment '是否启用',
    remark            varchar(500)    default ''                 comment '备注',
    create_by         varchar(64)     default ''                 comment '创建者',
    create_time 	  datetime                                   comment '创建时间',
    update_by         varchar(64)     default ''                 comment '更新者',
    update_time       datetime                                   comment '更新时间',
    primary key (item_type_id)
) engine=innodb auto_increment=200 comment = '物料产品分类表';

-- ----------------------------
-- 4、物料产品表
-- ----------------------------
drop table if exists mes_md_item;
create table mes_md_item (
    item_id           bigint(20)      not null auto_increment    comment '产品物料ID',
    item_code         varchar(64)     not null                   comment '产品物料编码',
    item_name         varchar(255)    not null                   comment '产品物料名称',
    specification     varchar(500)    default null               comment '规格型号',
    unit_of_measure   varchar(64)     not null                   comment '单位',
    item_or_product   varchar(20)     not null                   comment '产品物料标识',
    item_type_id      bigint(20)      default 0                  comment '物料类型ID',
    item_type_code    varchar(64)     default ''                 comment '物料类型编码',
    item_type_name    varchar(255)    default ''                 comment '物料类型名称',
    enable_flag       char(1)         default 'Y' not null       comment '是否启用',
    safe_stock_flag   char(1)         default 'N' not null       comment '是否设置安全库存',
    min_stock         double(12,4)    default 0                  comment '最低库存量',
    max_stock         double(12,4)    default 0                  comment '最大库存量',
    remark            varchar(500)    default ''                 comment '备注',
    create_by         varchar(64)     default ''                 comment '创建者',
    create_time 	    datetime                                 comment '创建时间',
    update_by         varchar(64)     default ''                 comment '更新者',
    update_time       datetime                                   comment '更新时间',
    primary key (item_id)
) engine=innodb auto_increment=200 comment = '物料产品表';