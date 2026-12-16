import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2597_the_number_of_beautiful_subsets/python'))

import pytest

from Solution2597_TheNumberOfBeautifulSubsets_Approach1 import Solution2597_TheNumberOfBeautifulSubsets_Approach1


def test_example1():
    assert Solution2597_TheNumberOfBeautifulSubsets_Approach1().beautifulSubsets([2, 4, 6], 2) == 4


def test_example2():
    assert Solution2597_TheNumberOfBeautifulSubsets_Approach1().beautifulSubsets([1], 1) == 1
