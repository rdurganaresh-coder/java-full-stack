import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0373_find_k_pairs_with_smallest_sums/python'))

import pytest

from Solution0373_FindKPairsWithSmallestSums import Solution0373_FindKPairsWithSmallestSums


def test_example1():
    assert Solution0373_FindKPairsWithSmallestSums().kSmallestPairs([1, 7, 11], [2, 4, 6], 3) == [[1, 2], [1, 4], [1, 6]]


def test_example2():
    assert Solution0373_FindKPairsWithSmallestSums().kSmallestPairs([1, 1, 2], [1, 2, 3], 2) == [[1, 1], [1, 1]]
