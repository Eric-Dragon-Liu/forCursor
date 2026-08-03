"""
小红的花圃抬高方案
二分答案：最大化最终最小高度
代价 = S * U + ceil(S / C) * F
"""

import sys


def can_achieve(h, heights, B, C, F, U):
    """判断能否将所有花圃抬高到至少 h，且总花费不超过 B。"""
    soil = 0
    for x in heights:
        if x < h:
            soil += h - x

    if soil == 0:
        return True

    # 填充费 + 运输费（卡车次数向上取整）
    cost = soil * U + (soil + C - 1) // C * F
    return cost <= B


def solve():
    data = list(map(int, sys.stdin.buffer.read().split()))
    if not data:
        return

    B, C, F, U, n = data[:5]
    heights = data[5:5 + n]

    # 下界：当前最小高度（花费 0）
    # 上界：至少抬高一处时，土壤量 S <= B // U（U >= 1）
    lo = min(heights)
    hi = lo + B // U + 1
    ans = lo

    while lo <= hi:
        mid = (lo + hi) // 2
        if can_achieve(mid, heights, B, C, F, U):
            ans = mid
            lo = mid + 1
        else:
            hi = mid - 1

    print(ans)


if __name__ == "__main__":
    solve()
