import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2644_find_the_maximum_divisibility_score/python'))

import pytest

from Solution2644_FindTheMaximumDivisibilityScore_Approach2 import Solution2644_FindTheMaximumDivisibilityScore_Approach2


def test_example1():
    assert Solution2644_FindTheMaximumDivisibilityScore_Approach2().maxDivScore([2, 9, 15, 50], [5, 3, 7, 2]) == 2


def test_example2():
    assert Solution2644_FindTheMaximumDivisibilityScore_Approach2().maxDivScore([4, 7, 9, 3, 9], [5, 2, 3]) == 3


def test_example3():
    assert Solution2644_FindTheMaximumDivisibilityScore_Approach2().maxDivScore([20, 14, 21, 10], [10, 16, 20]) == 10
