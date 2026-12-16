import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1674_minimum_moves_to_make_array_complementary/python'))

import pytest

from Solution1674_MinimumMovesToMakeArrayComplementary_Approach2 import Solution1674_MinimumMovesToMakeArrayComplementary_Approach2


def test_example1():
    assert Solution1674_MinimumMovesToMakeArrayComplementary_Approach2().minMoves([1, 2, 4, 3], 4) == 1


def test_example2():
    assert Solution1674_MinimumMovesToMakeArrayComplementary_Approach2().minMoves([1, 2, 2, 1], 2) == 2


def test_example3():
    assert Solution1674_MinimumMovesToMakeArrayComplementary_Approach2().minMoves([1, 2, 1, 2], 2) == 0
