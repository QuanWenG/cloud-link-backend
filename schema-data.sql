CREATE DATABASE IF NOT EXISTS cloud_link DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE cloud_link;

DROP TABLE IF EXISTS t_contact_message;
DROP TABLE IF EXISTS t_order;
DROP TABLE IF EXISTS t_admin;
DROP TABLE IF EXISTS t_contact_info;
DROP TABLE IF EXISTS t_news;
DROP TABLE IF EXISTS t_product;

CREATE TABLE t_product (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    type INT NOT NULL DEFAULT 0,
    name VARCHAR(100) NOT NULL,
    cpu VARCHAR(100) NOT NULL,
    gpu VARCHAR(100) NOT NULL DEFAULT '',
    ram VARCHAR(100) NOT NULL,
    ssd VARCHAR(100) NOT NULL,
    band_width VARCHAR(100) NOT NULL,
    data_charges VARCHAR(100) NOT NULL,
    address VARCHAR(100) NOT NULL,
    feature VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL DEFAULT 0.00
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE t_news (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    content VARCHAR(1000) NOT NULL,
    image_url VARCHAR(500) NOT NULL DEFAULT '',
    publish_date DATE NOT NULL,
    link_url VARCHAR(500) NOT NULL DEFAULT '',
    sort_order INT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE t_contact_info (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50) NOT NULL,
    title VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL DEFAULT '',
    phone VARCHAR(80) NOT NULL DEFAULT '',
    address VARCHAR(500) NOT NULL DEFAULT '',
    note VARCHAR(255) NOT NULL DEFAULT '',
    sort_order INT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE t_admin (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(80) NOT NULL UNIQUE,
    password VARCHAR(120) NOT NULL,
    display_name VARCHAR(100) NOT NULL DEFAULT '',
    role VARCHAR(50) NOT NULL DEFAULT '管理员',
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE t_contact_message (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(80) NOT NULL,
    phone VARCHAR(80) NOT NULL,
    email VARCHAR(120) NOT NULL,
    message VARCHAR(1000) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE t_order (
    id CHAR(36) PRIMARY KEY,
    product_id BIGINT NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    cpu VARCHAR(100) NOT NULL,
    gpu VARCHAR(100) NOT NULL DEFAULT '',
    ram VARCHAR(100) NOT NULL,
    ssd VARCHAR(100) NOT NULL,
    band_width VARCHAR(100) NOT NULL,
    data_charges VARCHAR(100) NOT NULL,
    address VARCHAR(100) NOT NULL,
    billing_cycle INT NOT NULL DEFAULT 1,
    quantity INT NOT NULL DEFAULT 1,
    customer_name VARCHAR(80) NOT NULL,
    phone VARCHAR(80) NOT NULL,
    email VARCHAR(120) NOT NULL,
    remark VARCHAR(1000) NOT NULL DEFAULT '',
    total_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    status VARCHAR(50) NOT NULL DEFAULT '待确认',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_order_product_id (product_id),
    CONSTRAINT fk_order_product FOREIGN KEY (product_id) REFERENCES t_product(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO t_product (type, name, cpu, gpu, ram, ssd, band_width, data_charges, address, feature, price) VALUES
(1, 'CPU基础云服务器', '2核', '', '4GB', '100GB', '5Gbps', '￥0.02/GB', '大陆', 'Deepseek Token不限量', 49.00),
(1, 'CPU进阶云服务器', '4核', '', '8GB', '200GB', '8Gbps', '￥0.018/GB', '大陆', '适合中小型业务部署', 99.00),
(2, 'GPU推理云服务器', '8核', 'RTX 4060 8GB', '32GB', '500GB', '10Gbps', '￥0.015/GB', '华南', '适合模型推理与图像生成', 399.00),
(2, 'GPU训练云服务器', '16核', 'RTX 4090 24GB', '64GB', '1TB', '20Gbps', '￥0.012/GB', '华东', '适合训练、微调与批量任务', 899.00);

INSERT INTO t_news (title, content, image_url, publish_date, link_url, sort_order) VALUES
('云智链发布新一代 GPU 推理实例', '新实例面向 AIGC、智能客服与知识库问答场景，提供更稳定的算力调度与更低的单位推理成本。', '/api/images/news/gpu-inference.png', '2026-04-20', '#', 1),
('云智链完成华南节点网络升级', '华南节点新增高带宽链路，进一步提升跨区域访问、模型下载和业务部署体验。', '/api/images/news/south-china-network.png', '2026-04-12', '#', 2),
('企业级私有化部署方案上线', '方案覆盖资源编排、权限隔离、监控告警与售后支持，帮助企业快速落地 AI 应用。', '/api/images/news/private-deployment.png', '2026-03-28', '#', 3),
('云智链启动校园开发者扶持计划', '面向高校团队开放算力优惠和技术答疑，支持毕业设计、创新项目和算法竞赛。', '/api/images/news/campus-developer.png', '2026-03-10', '#', 4),
('OpenClaw 一键部署模板更新', '模板新增环境检测、依赖安装和模型缓存能力，减少重复配置，提高部署成功率。', '/api/images/news/openclaw-template.png', '2026-02-25', '#', 5),
('云智链售后服务体系升级', '新增工单分级响应和远程协助流程，常见部署问题可在更短时间内得到处理。', '/api/images/news/support-upgrade.png', '2026-02-08', '#', 6);

INSERT INTO t_contact_info (category, title, email, phone, address, note, sort_order) VALUES
('合作', '商务合作', 'link@cloud-link.ai', '+86 13000000000', '', '适用于渠道合作、品牌联合与方案定制。', 1),
('技术', '技术支持', 'support@cloud-link.ai', '400-800-0000', '', '适用于部署、接口接入与故障排查。', 2),
('地址', '公司地址', '', '', '珠海市金湾区科技园 xx 号\n云智链创新中心 A 座 101 号', '工作时间：周一至周五 09:30 - 18:30', 3);

INSERT INTO t_admin (username, password, display_name, role, enabled) VALUES
('admin', 'admin', '系统管理员', '超级管理员', TRUE);
