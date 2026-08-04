"""
Xiaohongshu keyword ranking (ACM).

A word is a keyword if it appears at least 3 times.
Output keywords sorted by frequency descending, then lexicographically ascending.
"""

from collections import Counter
import sys


def main() -> None:
    line = sys.stdin.readline()
    words = line.split()
    if not words:
        return

    counts = Counter(words)
    keywords = [(w, c) for w, c in counts.items() if c >= 3]
    keywords.sort(key=lambda x: (-x[1], x[0]))

    for word, _ in keywords:
        print(word)


if __name__ == "__main__":
    main()
