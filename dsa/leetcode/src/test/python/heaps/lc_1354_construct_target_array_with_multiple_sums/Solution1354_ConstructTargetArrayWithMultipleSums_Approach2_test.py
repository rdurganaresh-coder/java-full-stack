import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1354_construct_target_array_with_multiple_sums/python'))

import pytest

from Solution1354_ConstructTargetArrayWithMultipleSums_Approach2 import Solution1354_ConstructTargetArrayWithMultipleSums_Approach2


def test_example1():
    assert Solution1354_ConstructTargetArrayWithMultipleSums_Approach2().isPossible([9, 3, 5]) == True


def test_example2():
    assert Solution1354_ConstructTargetArrayWithMultipleSums_Approach2().isPossible([1, 1, 1, 2]) == False


def test_example3():
    assert Solution1354_ConstructTargetArrayWithMultipleSums_Approach2().isPossible([8, 5]) == True
