import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2761_prime_pairs_with_target_sum/python'))

import pytest

from Solution2761_PrimePairsWithTargetSum_Approach2 import Solution2761_PrimePairsWithTargetSum_Approach2


def test_example1():
    assert Solution2761_PrimePairsWithTargetSum_Approach2().findPrimePairs(10) == [[3, 7], [5, 5]]


def test_example2():
    assert Solution2761_PrimePairsWithTargetSum_Approach2().findPrimePairs(2) == []
