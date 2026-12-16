import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2270_number_of_ways_to_split_array/python'))

import pytest

from Solution2270_NumberOfWaysToSplitArray_Approach1 import Solution2270_NumberOfWaysToSplitArray_Approach1


def test_example1():
    assert Solution2270_NumberOfWaysToSplitArray_Approach1().waysToSplitArray([10, 4, -8, 7]) == 2


def test_example2():
    assert Solution2270_NumberOfWaysToSplitArray_Approach1().waysToSplitArray([2, 3, 1, 0]) == 2
