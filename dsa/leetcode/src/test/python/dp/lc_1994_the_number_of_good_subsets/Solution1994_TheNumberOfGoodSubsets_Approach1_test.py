import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1994_the_number_of_good_subsets/python'))

import pytest

from Solution1994_TheNumberOfGoodSubsets_Approach1 import Solution1994_TheNumberOfGoodSubsets_Approach1


def test_example1():
    assert Solution1994_TheNumberOfGoodSubsets_Approach1().numberOfGoodSubsets([1, 2, 3, 4]) == 6


def test_example2():
    assert Solution1994_TheNumberOfGoodSubsets_Approach1().numberOfGoodSubsets([4, 2, 3, 15]) == 5
