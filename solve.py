"""
二维 0/1 背包：在时间 T、精力 H 约束下最大化开心值。
dp[j][k] = 耗时恰好 j、耗精力恰好 k 时的最大开心值。
"""

import sys


def solve():
    data = list(map(int, sys.stdin.buffer.read().split()))
    if not data:
        return

    n = data[0]
    T, H = data[1], data[2]
    events = []
    idx = 3
    for _ in range(n):
        t, h, a = data[idx], data[idx + 1], data[idx + 2]
        events.append((t, h, a))
        idx += 3

    # dp[j][k]: 时间 j、精力 k 下的最大开心值；未达状态为 -1
    dp = [[-1] * (H + 1) for _ in range(T + 1)]
    dp[0][0] = 0

    for t, h, a in events:
        # 倒序枚举，保证每个事件最多选一次
        for j in range(T, t - 1, -1):
            for k in range(H, h - 1, -1):
                if dp[j - t][k - h] >= 0:
                    cand = dp[j - t][k - h] + a
                    if cand > dp[j][k]:
                        dp[j][k] = cand

    ans = 0
    for j in range(T + 1):
        for k in range(H + 1):
            if dp[j][k] > ans:
                ans = dp[j][k]

    print(ans)


if __name__ == "__main__":
    solve()
