import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0485_max_consecutive_ones/python'))

import pytest

from Solution0485_MaxConsecutiveOnes_Approach2 import Solution0485_MaxConsecutiveOnes_Approach2


def test_example1():
    assert Solution0485_MaxConsecutiveOnes_Approach2().findMaxConsecutiveOnes([1, 1, 0, 1, 1, 1]) == 3


def test_example2():
    assert Solution0485_MaxConsecutiveOnes_Approach2().findMaxConsecutiveOnes([1, 0, 1, 1, 0, 1]) == 2
