import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_3523_make_array_non_decreasing/python'))

import pytest

from Solution3523_MakeArrayNonDecreasing_Approach3 import Solution3523_MakeArrayNonDecreasing_Approach3


def test_example1():
    assert Solution3523_MakeArrayNonDecreasing_Approach3().maximumPossibleSize([4, 2, 5, 3, 5]) == 3


def test_example2():
    assert Solution3523_MakeArrayNonDecreasing_Approach3().maximumPossibleSize([1, 2, 3]) == 3
