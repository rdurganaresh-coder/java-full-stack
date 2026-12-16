import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2552_count_increasing_quadruplets/python'))

import pytest

from Solution2552_CountIncreasingQuadruplets_Approach2 import Solution2552_CountIncreasingQuadruplets_Approach2


def test_example1():
    assert Solution2552_CountIncreasingQuadruplets_Approach2().countQuadruplets([1, 3, 2, 4, 5]) == 2


def test_example2():
    assert Solution2552_CountIncreasingQuadruplets_Approach2().countQuadruplets([1, 2, 3, 4]) == 0
