#!/usr/bin/env bash
# ==============================================================================
# Lab 01 - Part 1（对应 01 章：FHS 目录、魔数验身、云主机基线与 WSL2 性能边界）
# 运行环境：Windows WSL2 Ubuntu 26.04（切勿在 /mnt/c/ 下直接执行，请拷到 ~/linux-lab/）
# 填完后把脚本发给伴学教练做 Code Review（严禁写入任何真实公网 IP / 密码 / Key）
# ==============================================================================

# TODO 0（防御式脚本好习惯，提前养成）：
# 在下方补上一行 Bash 严格模式安全头（遇到报错、未定义变量或管道失败立即退出）

set -Eeuo pipefail

echo "========== 1. 主机身份与环境摸底 =========="
# TODO 1.1：打印内核版本与 CPU 架构（判断 x86_64 还是 aarch64）
uname -a

# TODO 1.2：查看当前 Ubuntu 发行版版本号文件
cat /etc/os-release

# TODO 1.3：一屏查看主机名、虚拟化平台（WSL/KVM）与系统信息
hostnamectl

# TODO 1.4：查看系统已运行时长与 1/5/15 分钟平均负载
uptime

echo "========== 2. 时区基线检查 =========="
# TODO 2.1：查看当前系统时区状态（仅查询，过滤出 Time zone 那一行）
# 思考：如果新买的 Ubuntu 云服务器显示 Etc/UTC，应该用哪条 sudo 命令改成上海时区？（可写在注释里）
timedatectl status | grep "Time zone"

echo "========== 3. 沙箱「毁」实验：CRLF 换行符与魔数验身 =========="
# TODO 3.1：在 /tmp/linux-lab/ 下安全创建沙箱目录（确保目录已存在时不报错）
cd /tmp/
mkdir -p linux-lab          #不清楚存在时候怎么避免报错
cd linux-lab/

# TODO 3.2：用 printf 生成一个带 Windows CRLF (\r\n) 的假脚本 /tmp/linux-lab/bad.sh
# 提示：内容只需两行：#!/usr/bin/env bash 和 echo hello（每行结尾故意加 \r\n）
# 并给它加上可执行权限

printf '#!/usr/bin/env bash\r\n echo hello\r\n' > bad.sh
chmod  +x bad.sh

# TODO 3.3：用「读魔数」的命令验身 /tmp/linux-lab/bad.sh，亲眼确认输出里出现 CRLF 字样

file bad.sh

# TODO 3.4：用 sed 去掉 /tmp/linux-lab/bad.sh 每行末尾的 \r，再次验身并尝试运行它

sed -i 's/\r$//' ./bad.sh
file bad.sh
./bad.sh

echo "========== 4. WSL2 性能边界实测：原生 ext4 vs /mnt/c (9P) =========="
# TODO 4.1：在原生 ext4 目录（如 ~/linux-lab/bench-ext4）创建并删除 500 个小文件，用 time 测耗时
# （提示：可用 touch配合花括号展开 {1..500}，或用 dd 测写入，测完记得清理临时目录）
mkdir -p /tmp/linux-lab/demo
time touch /tmp/linux-lab/demo/f_{1..500}.txt
rm -rf /tmp/linux-lab/demo


# TODO 4.2：先判断 /mnt/c 目录是否存在（保证脚本在云服务器上也能跑），
# 若存在，在 /mnt/c/temp-linux-lab/ 下重复同样 500 个小文件的创建与删除，用 time 对比耗时并清理
if [ -d "/mnt/c" ]; then
    mkdir -p /mnt/c/temp-linux-lab/demo
    time touch /mnt/c/temp-linux-lab/demo/f_{1..500}.txt
    rm -rf /mnt/c/temp-linux-lab
fi

echo "========== 自检完成 =========="
