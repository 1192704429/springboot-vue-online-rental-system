# 基于SpringBoot+Vue与协同过滤推荐的在线租房系统的设计与实现

本文围绕一个前后端分离的在线租房系统展开，该系统整合了协同过滤推荐算法与WebMagic爬虫技术，旨在构建一个功能完备、体验智能的数字化租房平台。

## 一、项目背景

随着城市化进程加速和人口流动频繁，传统的租房模式在信息透明度、匹配效率和用户体验上面临诸多挑战。本系统旨在解决租房市场中信息不对称、房源筛选困难、缺乏个性化推荐等问题，通过构建一个集房源管理、在线交易、智能推荐于一体的平台，为租客、房东及平台管理者提供高效、便捷、安全的服务。

## 二、功能模块介绍

本系统采用前后端分离架构，主要分为三个独立的系统端：用户端（租客前台）、房东端（业务端）以及管理员端。

| 角色   | 所属端             |
| :----- | :----------------- |
| 租客   | 用户端（租客前台） |
| 房东   | 房东端（业务端）   |
| 管理员 | 管理员端           |


![功能模块图](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/azhou_promotion/img/module_structure/func_module_cfd3545cf7c740daa9087bd34fbfcfb8.png)


## 三、技术栈说明

前端：Vue2、Element UI

后端：Spring Boot、MyBatis-Plus

数据库与中间件：MySQL

## 四、核心模块介绍

#### 管理员端

##### 管理员

- 功能点表格

| 功能模块         | 功能描述                                                     |
| :--------------- | :----------------------------------------------------------- |
| 后台登录与工作台 | 仅限后台账号登录，查看平台运营数据统计概览。                 |
| 基础信息维护     | 维护房东、租客账号信息，管理城市/区域数据，配置首页轮播图与平台公告。 |
| 房源审核管理     | 审核房东提交的房源信息，状态可从“待审核”变更为“通过”或“拒绝”（可填写拒绝原因），并可对已审核房源执行上架、下架操作。 |
| 交互信息处理     | 统一处理用户提交的看房预约申请与房源留言信息。               |
| 租赁订单审核     | 审核租客提交的租赁订单，状态可从“待审核”变更为“通过”或“未通过”，并维护关联的合同信息、租期、支付状态与用户评价。 |

##### 界面展示

登录页：管理员输入账号密码，登录租房系统后台

![登录页：管理员输入账号密码，登录租房系统后台](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/732f710e-5780-4308-8210-a25d9cf47bd5.png)

工作台页：查看运营数据，快捷进入各业务模块

![工作台页：查看运营数据，快捷进入各业务模块](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/6c5393e3-5ed1-4e8d-8dd0-1819ac33340f.png)

首页轮播管理：管理平台首页轮播图，支持增删改操作

![首页轮播管理：管理平台首页轮播图，支持增删改操作](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/b685a335-ef8f-4406-82fc-5d09cdc139f9.png)

平台公告管理页：管理员对平台公告进行增删改查管理

![平台公告管理页：管理员对平台公告进行增删改查管理](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/5ea14a31-d40b-4016-811a-0c6c963a9f55.png)

公告编辑页：管理员编辑平台公告内容，可保存修改

![公告编辑页：管理员编辑平台公告内容，可保存修改](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/0187939b-89f1-4707-8587-9191e952aa11.png)

公告编辑页：编辑平台公告信息，保存修改后的公告内容

![公告编辑页：编辑平台公告信息，保存修改后的公告内容](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/86328888-2dfb-4e1b-803c-8ae53bd68e80.png)

城市管理页：管理员维护系统内的城市基础信息

![城市管理页：管理员维护系统内的城市基础信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/c66151a0-5508-419a-8cc1-05ac4aa67a4c.png)

区域管理页：管理员维护租房系统的城市区域信息

![区域管理页：管理员维护租房系统的城市区域信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/734decb7-e790-4c1f-897c-cc6b20f81bee.png)

租客用户管理页：管理员查看并管理平台的租客用户信息

![租客用户管理页：管理员查看并管理平台的租客用户信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/025228b5-1fb4-48d7-80ab-589289dcc16b.png)

房东管理页：管理员查看并维护平台的房东信息

![房东管理页：管理员查看并维护平台的房东信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/7ae9ea4a-9dc7-407e-84d5-2c9427f79581.png)

房源管理页：管理员修改租房房源的相关信息

![房源管理页：管理员修改租房房源的相关信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/c7dc63a5-7b4c-404c-8ad7-7b48a4ff3e84.png)

房源管理：管理员查看并管理平台的所有房源

![房源管理：管理员查看并管理平台的所有房源](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/38e4aad9-e0ef-4dd1-8d46-16ba63304279.png)

看房预约管理页：管理员查看并处理所有用户的看房预约

![看房预约管理页：管理员查看并处理所有用户的看房预约](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/7ffed5c6-d077-4848-83ec-c6471f53bc2d.png)

用户留言管理页：查看并处理用户针对房源的留言咨询

![用户留言管理页：查看并处理用户针对房源的留言咨询](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/426136dd-e950-4291-89d8-5b0ecaa189a6.png)


#### 房东端（业务端）

##### 房东

- 功能点表格

| 功能模块       | 功能描述                                                     |
| :------------- | :----------------------------------------------------------- |
| 房源发布与管理 | 登录后发布新房源或维护已有房源信息，发布后需经平台审核通过方可在前台展示。 |
| 个人中心       | 查看个人名下所有房源的状态，查看并处理租客的留言与看房预约申请。 |
| 订单跟进       | 查看并跟进与自己房源相关的租赁订单状态及进展。               |

##### 界面展示

房源发布编辑页：填写房源信息，发布或编辑出租房源

![房源发布编辑页：填写房源信息，发布或编辑出租房源](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/9f7100c2-eed8-41ac-821d-cec9aff18de6.png)

房源管理页：查看并管理自己名下发布的所有租房房源

![房源管理页：查看并管理自己名下发布的所有租房房源](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/50c357e0-e72f-4a29-8d36-c7ac64026a82.png)

预约管理页：查看用户提交的房源看房预约信息

![预约管理页：查看用户提交的房源看房预约信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/e51f916a-7812-404b-8aba-ca8973af6b46.png)

留言管理页：查看用户给房源的留言，可进行回复

![留言管理页：查看用户给房源的留言，可进行回复](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/0d07314a-b5ff-4523-8106-7c4e93663c0c.png)

订单详情页：房东查看名下房源的租赁订单详情信息

![订单详情页：房东查看名下房源的租赁订单详情信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/de95f945-2953-4725-8971-841971a3fe58.png)

合同发起页：填写信息发起房屋租赁合同

![合同发起页：填写信息发起房屋租赁合同](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/5dc72a38-0a05-40a2-8609-6fcd7533bfb1.png)


#### 用户端（租客前台）

##### 租客

- 功能点表格

| 功能模块       | 功能描述                                                     |
| :------------- | :----------------------------------------------------------- |
| 房源浏览与搜索 | 浏览房源列表与详情，支持多种条件搜索筛选房源。               |
| 个性化推荐     | 系统调用协同过滤推荐接口，为用户展示个性化的房源推荐列表。   |
| 房源交互       | 对心仪房源进行留言咨询、提交看房预约申请。                   |
| 租赁下单       | 提交租赁订单，进入平台审核流程。                             |
| 个人中心       | 管理个人资料，查看所有订单的状态、支付情况，并进行租后评价。 |
| 数据扩展支持   | 项目内包含基于WebMagic的爬虫采集说明/代码，可用于扩展或更新房源数据来源。 |

##### 界面展示

注册页：填写注册信息，创建租房平台新账号

![注册页：填写注册信息，创建租房平台新账号](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/d7d69911-8b12-4154-8a85-1dff555d4c8c.png)

登录页：租客填写信息登录在线租房系统

![登录页：租客填写信息登录在线租房系统](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/4ce7fe6d-e02e-4476-8a6c-25b63dc58df6.png)

首页：浏览推荐房源，查看租房相关资讯信息

![首页：浏览推荐房源，查看租房相关资讯信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/ab42a32e-0849-48b4-8ede-e877cfc969bb.png)

房源列表页：展示搜索筛选后的租房房源结果列表

![房源列表页：展示搜索筛选后的租房房源结果列表](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/7ff85a3a-3386-4ce9-8e96-253bf7da299c.png)

详情页：展示租房房源详情，支持用户预约看房

![详情页：展示租房房源详情，支持用户预约看房](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/fbe42e34-4122-4bd8-8542-470bc43b9883.png)

详情页：给意向房源的房东发送咨询留言

![详情页：给意向房源的房东发送咨询留言](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/014aeaa6-35f0-42e3-88a6-d67e386fdcb7.png)

详情页：展示深圳南山区新楼盘房价相关资讯

![详情页：展示深圳南山区新楼盘房价相关资讯](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/1d466449-6b6d-443c-8c24-a32238e6e0a9.png)

房源详情页：填写预约信息，提交实地看房预约申请

![房源详情页：填写预约信息，提交实地看房预约申请](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/a0170ba1-d799-4332-852c-66cc94a5dfd7.png)

预约记录页：租客查看自己的看房预约记录

![预约记录页：租客查看自己的看房预约记录](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/48612e6b-8e3c-4f9b-81e4-3ce46babfad3.png)

订单管理页：租客查看个人租赁订单的信息和状态

![订单管理页：租客查看个人租赁订单的信息和状态](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/6723b9f4-1239-465f-802d-7e1ab2b27f20.png)

留言管理页：查看给房源发送过的历史留言

![留言管理页：查看给房源发送过的历史留言](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/9c412d69-a961-4139-8e48-41678c4021bf.png)

公告列表页：展示平台租房公告，推荐热门租房房源

![公告列表页：展示平台租房公告，推荐热门租房房源](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/e6d00817-8595-4a88-8d7e-a3ed9265a1a1.png)

个人信息页：租客编辑维护个人账号信息

![个人信息页：租客编辑维护个人账号信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-06/6fd9fb72-3a60-4a2f-8064-61f1488778d7.png)


## 五、主要业务流程

1. 房东注册/登录后，在房东端发布房源信息并提交平台审核。
2. 管理员在后台对房源进行审核，审核通过后房源上架展示。
3. 租客在前台浏览、搜索房源，系统根据其行为通过协同过滤算法进行个性化推荐。
4. 租客对房源进行留言或预约看房，房东在个人中心查看并处理。
5. 租客选定房源后提交租赁订单。
6. 管理员审核租赁订单，审核通过后，租客完成支付，租赁合同生效。
7. 租约结束后，租客可对房源和租赁体验进行评价。

## 六、项目拓展性

本项目具备良好的功能与技术拓展性。在功能上，可考虑集成在线电子签章系统以完善线上合同流程，增加在线支付与账单管理模块，或引入信用评估体系。在技术上，推荐算法可进一步优化为混合推荐模型，爬虫模块可扩展至更多房源数据平台以丰富数据源，系统架构也可向微服务化演进以支撑更大的业务规模。

## 代码说明 

本仓库为项目的 **后端核心代码部分** 主要用于展示系统的业务设计思路与后端实现方式 出于学习展示与版权保护考虑 前端实现、完整数据库脚本及部署配置未在本仓库中公开 

## 项目交流 

本项目用于学习与展示 如需项目完整功能演示、答辩说明或技术交流 请前往作者 GitHub 主页查看联系方式