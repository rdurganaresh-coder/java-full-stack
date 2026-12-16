import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2210_count_hills_and_valleys_in_an_array/python'))

import pytest

from Solution2210_CountHillsAndValleysInAnArray_Approach1 import Solution2210_CountHillsAndValleysInAnArray_Approach1


def test_example1():
    assert Solution2210_CountHillsAndValleysInAnArray_Approach1().countHillValley([2, 4, 1, 1, 6, 5]) == 3


def test_example2():
    assert Solution2210_CountHillsAndValleysInAnArray_Approach1().countHillValley([6, 6, 5, 5, 4, 1]) == 0
