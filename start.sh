#!/bin/bash

echo "========================================"
echo "    洗车预约系统启动脚本"
echo "========================================"
echo

echo "[1/3] 检查Java环境..."
if ! command -v java &> /dev/null; then
    echo "错误: 未检测到Java环境，请先安装Java 17+"
    exit 1
fi
echo "Java环境检查通过"
echo

echo "[2/3] 检查Node.js环境..."
if ! command -v node &> /dev/null; then
    echo "错误: 未检测到Node.js环境，请先安装Node.js 20+"
    exit 1
fi
echo "Node.js环境检查通过"
echo

echo "[3/3] 启动服务..."
echo

echo "正在启动Spring Boot后端服务..."
cd wyy-backend-spring
mvn spring-boot:run &
BACKEND_PID=$!
cd ..

echo "等待后端服务启动 (5秒)..."
sleep 5

echo "正在启动Vue前端服务..."
cd wyy-frontend
npm run dev &
FRONTEND_PID=$!
cd ..

echo
echo "========================================"
echo "    服务启动完成!"
echo "========================================"
echo "后端服务: http://localhost:8081"
echo "前端服务: http://localhost:5174"
echo "========================================"
echo "按 Ctrl+C 停止所有服务"

# 等待用户中断
trap "echo '正在停止服务...'; kill $BACKEND_PID $FRONTEND_PID 2>/dev/null; exit" INT
wait
