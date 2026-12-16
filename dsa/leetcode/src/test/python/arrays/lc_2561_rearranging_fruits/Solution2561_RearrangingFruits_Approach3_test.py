import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2561_rearranging_fruits/python'))

import pytest

from Solution2561_RearrangingFruits_Approach3 import Solution2561_RearrangingFruits_Approach3


def test_example1():
    assert Solution2561_RearrangingFruits_Approach3().minCost([4, 2, 2, 2], [1, 4, 1, 2]) == 1


def test_example2():
    assert Solution2561_RearrangingFruits_Approach3().minCost([2, 3, 4, 1], [3, 2, 5, 1]) == -1
