import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2600_k_items_with_the_maximum_sum/python'))

import pytest

from Solution2600_KItemsWithTheMaximumSum_Approach2 import Solution2600_KItemsWithTheMaximumSum_Approach2


def test_example1():
    assert Solution2600_KItemsWithTheMaximumSum_Approach2().kItemsWithMaximumSum(3, 2, 0, 2) == 2


def test_example2():
    assert Solution2600_KItemsWithTheMaximumSum_Approach2().kItemsWithMaximumSum(3, 2, 0, 4) == 3
