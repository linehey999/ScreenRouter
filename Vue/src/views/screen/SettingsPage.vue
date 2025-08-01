<template>
  <div class="settings-page">
    <h2>系统设置</h2>
    <div class="settings-grid">
      <div class="setting-card">
        <div class="setting-title">显示设置</div>
        <div class="setting-content">
          <p>分辨率: 1920x1080</p>
          <p>刷新率: 60Hz</p>
          <p>亮度: 80%</p>
        </div>
      </div>
      <div class="setting-card">
        <div class="setting-title">网络设置</div>
        <div class="setting-content">
          <p>IP地址: 192.168.1.100</p>
          <p>端口: 8080</p>
          <p>状态: 在线</p>
        </div>
      </div>
      <div class="setting-card">
        <div class="setting-title">安全设置</div>
        <div class="setting-content">
          <p>防火墙: 启用</p>
          <p>加密: SSL/TLS</p>
          <p>认证: 已启用</p>
        </div>
      </div>
      <div class="setting-card">
        <div class="setting-title">维护信息</div>
        <div class="setting-content">
          <p>版本: v1.0.0</p>
          <p>更新时间: 2024-01-15</p>
          <p>状态: 正常</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'SettingsPage'
}
</script>

<style scoped>
.settings-page {
  height: 100%;
  padding: 40px;
}

.settings-page h2 {
  font-size: 36px;
  margin-bottom: 40px;
  text-align: center;
}

.settings-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
  height: calc(100% - 100px);
}

.setting-card {
  background: rgba(255, 255, 255, 0.1);
  backdrop-filter: blur(10px);
  border-radius: 15px;
  padding: 30px;
  border: 1px solid rgba(255, 255, 255, 0.2);
  transition: transform 0.3s ease;
}

.setting-card:hover {
  transform: translateY(-5px);
}

.setting-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #409eff;
}

.setting-content p {
  margin: 10px 0;
  font-size: 16px;
  line-height: 1.6;
}

@media (max-width: 768px) {
  .settings-grid {
    grid-template-columns: 1fr;
  }
}
</style> 