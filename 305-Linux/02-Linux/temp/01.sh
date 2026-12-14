mkdir -p /tmp/flashback/lab/bin
printf '#!/usr/bin/env bash\n echo ok ' > /tmp/flashback/lab/bin/demo.sh
chmod +x /tmp/flashback/lab/bin/demo.sh
file /tmp/flashback/lab/bin/demo.sh
timedatectl  status | grep "Time zone"


touch /tmp/flashback/lab/t_{1..5}.txt

#并列出该目录内容核验它们都在目标目录里不会