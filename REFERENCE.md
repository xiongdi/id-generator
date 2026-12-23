# 参考实现与测试基准

本仓库的第一定位是 **ID 生成算法的参考实现与测试/性能基准**，其次才是可选的 Maven SDK。

## 已有资产

- **38 种算法参考实现**：`id-generator-core`（JDK 8+，无第三方依赖），每种算法在 `docs/ID生成算法介绍/` 有独立文档。
- **性能基准**：`id-generator-benchmark` 基于 JMH，支持跨算法吞吐/延迟对比；运行：`mvn exec:java -pl id-generator-benchmark`。
- **行为验证**：`id-generator-core` 单元测试与示例应用（`id-generator-web`）提供可复现的调用样例与输出。
- **接入模块**：Spring/Redis、Vert.x、Solon、Spring Data JDBC/JPA 等模块用于把参考实现接到真实应用。
- **已发布构件**：Maven Central `uno.xifan:id-generator-core` 等，可作为稳定基线。

## 作为参考基准使用

1. 对照 `docs/ID生成算法介绍/` 的算法描述检查语义与边界条件。
2. 用 `id-generator-benchmark` 对比吞吐/延迟，建立性能基线。
3. 用 `id-generator-core` 的 API 与行为作为自研或 AI 生成实现的对照 oracle。
4. 如只做验证，不必引入分布式模块；直接使用 `id-generator-core` 即可。

## 测试向量与 Oracle 路线

- [ ] 为每个算法提供固定参数（起始时间、节点/工作位、序列、随机种子）的 JSON 测试向量与预期输出
- [ ] 测试向量按算法语义分组，标注时间依赖与随机性边界
- [ ] 在 CI 中把参考实现输出与测试向量比对，形成回归基线
- [ ] 提供跨语言/第三方实现对照说明（AI 生成代码验收基准）

## 说明

本仓库不再以“又一个分布式 ID 生成器 SDK”作为核心卖点；Maven Central 构件和集成模块保留，供直接复用或作为对照基线。
