import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0954_array_of_doubled_pairs/python'))

import pytest

from Solution0954_ArrayOfDoubledPairs_Approach2 import Solution0954_ArrayOfDoubledPairs_Approach2


def test_example1():
    assert Solution0954_ArrayOfDoubledPairs_Approach2().canReorderDoubled([3, 1, 3, 6]) == False


def test_example2():
    assert Solution0954_ArrayOfDoubledPairs_Approach2().canReorderDoubled([2, 1, 2, 6]) == False


def test_example3():
    assert Solution0954_ArrayOfDoubledPairs_Approach2().canReorderDoubled([4, -2, 2, -4]) == True
