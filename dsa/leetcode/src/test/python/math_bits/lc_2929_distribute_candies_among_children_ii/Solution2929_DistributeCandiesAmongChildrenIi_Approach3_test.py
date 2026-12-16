import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2929_distribute_candies_among_children_ii/python'))

import pytest

from Solution2929_DistributeCandiesAmongChildrenIi_Approach3 import Solution2929_DistributeCandiesAmongChildrenIi_Approach3


def test_example1():
    assert Solution2929_DistributeCandiesAmongChildrenIi_Approach3().distributeCandies(5, 2) == 3


def test_example2():
    assert Solution2929_DistributeCandiesAmongChildrenIi_Approach3().distributeCandies(3, 3) == 10
