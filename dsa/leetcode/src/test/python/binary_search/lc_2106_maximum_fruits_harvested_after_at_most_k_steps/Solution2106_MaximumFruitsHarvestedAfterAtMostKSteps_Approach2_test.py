import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2106_maximum_fruits_harvested_after_at_most_k_steps/python'))

import pytest

from Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2 import Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2


def test_example1():
    assert Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2().maxTotalFruits([[2, 8], [6, 3], [8, 6]], 5, 4) == 9


def test_example2():
    assert Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2().maxTotalFruits([[0, 9], [4, 1], [5, 7], [6, 2], [7, 4], [10, 9]], 5, 4) == 14


def test_example3():
    assert Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2().maxTotalFruits([[0, 3], [6, 4], [8, 5]], 3, 2) == 0
