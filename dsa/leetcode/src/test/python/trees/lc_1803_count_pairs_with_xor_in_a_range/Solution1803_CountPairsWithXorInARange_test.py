import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1803_count_pairs_with_xor_in_a_range/python'))

import pytest

from Solution1803_CountPairsWithXorInARange import Solution1803_CountPairsWithXorInARange


def test_example1():
    assert Solution1803_CountPairsWithXorInARange().countPairs([1, 4, 2, 7], 2, 6) == 6


def test_example2():
    assert Solution1803_CountPairsWithXorInARange().countPairs([9, 8, 4, 2, 1], 5, 14) == 8
