# 基于 MapReduce 的股票量化数据清洗与可视化分析

## 📖 项目简介
本项目为一个完整的大数据处理与可视化实训项目。主要功能包括基于 Hadoop MapReduce 框架对原始股票行情数据进行数据清洗（如数据去重、缺失值处理等），并进行多头因子等量化指标的计算分析。处理后的数据通过 Web 前端使用 ECharts 进行直观的图表可视化展示。

## 📁 项目结构
```text
.
├── quantmarket/               # 后端 Java MapReduce 模块
│   ├── src/                   # Java 源代码
│   ├── pom.xml                # Maven 配置文件
│   └── target/                # 编译生成的目录 (包含打包好的 jar 包)
├── web/                       # 前端可视化模块
│   ├── index.html             # ECharts 可视化主页面
│   └── echarts_data.js        # ECharts 图表数据脚本
├── market_raw.csv             # 原始股票数据集
├── 项目实训报告.docx             # 项目实训报告
└── 项目汇报PPT.pptx           # 项目汇报 PPT
```

## 🛠️ 环境依赖
*   **Hadoop 集群**：用于运行 MapReduce 任务（推荐版本 3.x，如 3.3.4）。
*   **Java 环境**：JDK 8。
*   **Web 服务器**：任何可以启动本地静态服务的工具（如 Python `http.server`、Node.js `http-server` 或 VS Code 的 Live Server 插件等）。

## 🚀 运行步骤

### 1. 数据处理 (MapReduce)
1. 首先进入 `quantmarket` 目录下使用 Maven 打包项目：
   ```bash
   cd quantmarket
   mvn clean package
   ```
2. 打包完成后，jar 包会生成在 `quantmarket/target/` 目录下（如 `quantmarket-1.0-SNAPSHOT.jar`）。
3. 将数据上传到 HDFS，并通过 Hadoop 提交作业：
   ```bash
   # 示例命令 (请根据实际类名和输入输出路径调整)
   hadoop jar target/quantmarket-1.0-SNAPSHOT.jar org.iflytek.mr.clean.MarketCleanDriver /输入路径 /输出路径
   ```

### 2. 数据可视化 (Web 前端)
为了解决浏览器跨域加载本地数据的问题，前端页面需要挂载在本地服务器上运行。
1. 进入项目根目录或者 `web` 目录。
2. 启动本地服务器，例如使用 Python 3：
   ```bash
   python -m http.server 8000
   ```
3. 打开浏览器访问：`http://localhost:8000/web/index.html` 即可查看清洗后或计算因子的 ECharts 数据大屏。
