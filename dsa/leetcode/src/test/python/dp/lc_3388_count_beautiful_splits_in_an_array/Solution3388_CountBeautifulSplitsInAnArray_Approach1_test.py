import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3388_count_beautiful_splits_in_an_array/python'))

import pytest

from Solution3388_CountBeautifulSplitsInAnArray_Approach1 import Solution3388_CountBeautifulSplitsInAnArray_Approach1


def test_example1():
    assert Solution3388_CountBeautifulSplitsInAnArray_Approach1().beautifulSplits([1, 1, 2, 1]) == 2


def test_example2():
    assert Solution3388_CountBeautifulSplitsInAnArray_Approach1().beautifulSplits([1, 2, 3, 4]) == 0
