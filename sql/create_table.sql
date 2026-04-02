# 数据库初始化

-- 创建库
create database if not exists ai_werewolf;

-- 切换库
use ai_werewolf;

-- 用户表
-- 以下是建表语句


-- 用户表
create table if not exists user
(
    id           bigint auto_increment comment 'id' primary key,
    userAccount  varchar(256)                           not null comment '账号',
    userPassword varchar(512)                           not null comment '密码',
    userName     varchar(256)                           null comment '用户昵称',
    userAvatar   varchar(1024)                          null comment '用户头像',
    userProfile  varchar(512)                           null comment '用户简介',
    userRole     varchar(256) default 'user'            not null comment '用户角色：user/admin',
    editTime     datetime     default CURRENT_TIMESTAMP not null comment '编辑时间',
    createTime   datetime     default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime   datetime     default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete     tinyint      default 0                 not null comment '是否删除',
    UNIQUE KEY uk_userAccount (userAccount),
    INDEX idx_userName (userName)
    ) comment '用户' collate = utf8mb4_unicode_ci;

-- 1. 对局主表
create table game_record
(
    id           bigint auto_increment comment '对局ID' primary key,
    gameCode     varchar(32)                            not null comment '房间号',
    gameStatus   tinyint  default 0                     not null comment '对局状态 0-未开始 1-进行中 2-已结束',
    gameResult   tinyint  default 0                     not null comment '对局结果 0-未结束 1-狼人胜利 2-好人胜利',
    playerNum    tinyint  default 6                     not null comment '游戏人数',
    roleConfig   varchar(64) default '2狼2民1预言1女巫' not null comment '角色配置',
    priority     int      default 0                     not null comment '人工标星 0-普通 1-精选 2-置顶',
    userId       bigint                                not null comment '创建用户ID',
    editTime     datetime default CURRENT_TIMESTAMP    not null comment '编辑时间',
    createTime   datetime default CURRENT_TIMESTAMP    not null comment '创建时间',
    updateTime   datetime default CURRENT_TIMESTAMP    not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete     tinyint  default 0                     not null comment '是否删除 0-否 1-是',
    index idx_userId (userId),
    index idx_priority (priority)
) comment '狼人杀对局主表' collate = utf8mb4_unicode_ci;

-- 2. 对局玩家表（纯净通用：玩家/上帝/角色/座位/存活）
create table game_player
(
    id            bigint auto_increment comment '玩家ID' primary key,
    gameId        bigint                              not null comment '对局ID',
    playerType    tinyint  default 0                  not null comment '玩家类型 0-AI 1-玩家',
    seatNum       tinyint                             not null comment '座位号',
    modelName     varchar(32)                         not null comment 'AI模型名称',
    modelCode     varchar(32)                         not null comment 'AI模型标识',
    characterTag  varchar(16) default 'neutral'       not null comment '性格标签',
    roleType      tinyint  default 0                  not null comment '角色 0-平民 1-狼人 2-预言家 3-女巫 4-猎人',
    isAlive       tinyint  default 1                  not null comment '是否存活 0-死亡 1-存活',
    createTime    datetime default CURRENT_TIMESTAMP   not null comment '创建时间',
    updateTime    datetime default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete      tinyint  default 0                  not null comment '是否删除',
    index idx_gameId (gameId)
) comment '对局玩家表' collate = utf8mb4_unicode_ci;

-- 3. 玩家角色状态表-可以用redis实现
create table game_player_status
(
    id           bigint auto_increment comment '状态ID' primary key,
    gameId       bigint                              not null comment '对局ID',
    playerId     bigint                              not null comment '玩家ID',
    statusKey    varchar(32)                         not null comment '状态键 witchHeal/ witchPoison/ hunterShoot',
    statusValue  tinyint  default 1                  not null comment '状态值 0-禁用 1-可用',
    statusDesc   varchar(64)                         null comment '状态描述',
    createTime   datetime default CURRENT_TIMESTAMP   not null comment '创建时间',
    updateTime   datetime default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete     tinyint  default 0                  not null comment '是否删除',
    unique key uk_player_status (gameId, playerId, statusKey),
    index idx_playerId (playerId)
) comment '玩家角色技能状态表' collate = utf8mb4_unicode_ci;

-- 4. 对局轮次表
create table game_round
(
    id              bigint auto_increment comment '轮次ID' primary key,
    gameId          bigint                              not null comment '对局ID',
    roundNum        int                                 not null comment '轮次编号',
    roundStage      tinyint  default 0                  not null comment '阶段 0-黑夜 1-白天发言 2-投票放逐 3-放逐遗言',
    godSpeakOrder   varchar(256)                        null comment '上帝指定发言顺序 玩家ID逗号分隔',
    startTime       datetime                            null comment '轮次开始时间',
    endTime         datetime                            null comment '轮次结束时间',
    createTime      datetime default CURRENT_TIMESTAMP   not null comment '创建时间',
    updateTime      datetime default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete        tinyint  default 0                  not null comment '是否删除',
    index idx_gameId (gameId)
) comment '对局轮次表' collate = utf8mb4_unicode_ci;

-- 5. 发言&遗言&公告表
create table round_speech
(
    id             bigint auto_increment comment '发言ID' primary key,
    gameId         bigint                              not null comment '对局ID',
    roundId        bigint                              not null comment '轮次ID',
    playerId       bigint                              not null comment '发言玩家ID 0=上帝',
    speechSeq      int                                 not null comment '发言顺序序号',
    speechType     tinyint  default 1                  not null comment '发言类型 1-公开发言 2-放逐遗言 3-上帝公告',
    speechContent  mediumtext                          null comment '发言内容',
    visibleScope   tinyint  default 1                  not null comment '可见范围 1-全体公开 2-上帝+玩家私密',
    speakTime      datetime default CURRENT_TIMESTAMP   not null comment '发言时间',
    createTime     datetime default CURRENT_TIMESTAMP   not null comment '创建时间',
    updateTime     datetime default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete       tinyint  default 0                  not null comment '是否删除',
    index idx_gameRound (gameId, roundId),
    index idx_playerId (playerId)
) comment '发言&遗言&上帝公告表' collate = utf8mb4_unicode_ci;

-- 6. 夜间行动表（刀人/验人/解药/毒药/开枪）
create table game_action
(
    id             bigint auto_increment comment '行动ID' primary key,
    gameId         bigint                              not null comment '对局ID',
    roundId        bigint                              not null comment '轮次ID',
    playerId       bigint                              not null comment '行动玩家ID',
    targetId       bigint                              null comment '目标玩家ID',
    actionType     tinyint                             not null comment '行动类型 1-狼人刀人 2-预言家验人 3-女巫解药 4-女巫毒药 5-猎人开枪',
    actionResult   tinyint  default 1                  not null comment '行动结果 0-失败 1-成功',
    actionMsg      varchar(128)                        null comment '上帝公告/验人结果',
    witchKnifeInfo bigint   default 0                  not null comment '女巫可见刀口 0-无',
    createTime     datetime default CURRENT_TIMESTAMP   not null comment '创建时间',
    updateTime     datetime default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete       tinyint  default 0                  not null comment '是否删除',
    index idx_gameRound (gameId, roundId)
) comment '游戏夜间行动表' collate = utf8mb4_unicode_ci;

-- 7. 投票放逐表
create table game_vote
(
    id                bigint auto_increment comment '投票记录ID' primary key,
    gameId            bigint                              not null comment '对局ID',
    roundId           bigint                              not null comment '轮次ID',
    voteType          tinyint  default 0                  not null comment '投票类型 0-公投 1-PK投票',
    voteDetail        varchar(512)                        null comment '投票详情 格式：1投3;2投3;3投5',
    exilePlayerId     bigint   default 0                  not null comment '最终被放逐玩家ID 0-无人放逐',
    exileWillSpeechId bigint   default 0                  not null comment '放逐遗言ID 关联round_speech.id',
    voteTime          datetime default CURRENT_TIMESTAMP   not null comment '投票时间',
    createTime        datetime default CURRENT_TIMESTAMP   not null comment '创建时间',
    updateTime        datetime default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete          tinyint  default 0                  not null comment '是否删除',
    index idx_gameRound (gameId, roundId)
) comment '游戏投票放逐表(一轮一条记录)' collate = utf8mb4_unicode_ci;

-- 8. 对局评价表（AI自评+MVP投票）
create table game_evaluation
(
    id            bigint auto_increment comment '评价ID' primary key,
    gameId        bigint                              not null comment '对局ID',
    playerId      bigint                              not null comment '评价玩家ID',
    selfEvaluate  varchar(200)                          null comment 'AI自我评价',
    mvpVoteId     bigint                              null comment 'MVP投票玩家ID',
    evaluateTime  datetime default CURRENT_TIMESTAMP   not null comment '评价时间',
    createTime    datetime default CURRENT_TIMESTAMP   not null comment '创建时间',
    updateTime    datetime default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete      tinyint  default 0                  not null comment '是否删除',
    index idx_gameId (gameId)
) comment '对局评价表' collate = utf8mb4_unicode_ci;