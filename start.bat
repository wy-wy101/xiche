@echo off
echo ========================================
echo    洗车预约系统启动脚本
echo ========================================
echo.

echo [1/3] 检查Java环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未检测到Java环境，请先安装Java 17+
    pause
    exit /b 1
)
echo Java环境检查通过
echo.

echo [2/3] 检查Node.js环境...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未检测到Node.js环境，请先安装Node.js 20+
    pause
    exit /b 1
)
echo Node.js环境检查通过
echo.

echo [3/3] 启动服务...
echo.

echo 正在启动Spring Boot后端服务...
start "Spring Boot Backend" cmd /k "cd wyy-backend-spring && mvn spring-boot:run"

echo 等待后端服务启动 (5秒)...
timeout /t 5 /nobreak >nul

echo 正在启动Vue前端服务...
start "Vue Frontend" cmd /k "cd wyy-frontend && npm run dev"

echo.
echo ========================================
echo    服务启动完成!
echo ========================================
echo 后端服务: http://localhost:8081
echo 前端服务: http://localhost:5196
echo ========================================
echo 按任意键关闭此窗口...
pause >nul
