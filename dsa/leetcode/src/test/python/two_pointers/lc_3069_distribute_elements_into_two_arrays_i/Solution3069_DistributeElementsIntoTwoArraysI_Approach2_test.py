import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3069_distribute_elements_into_two_arrays_i/python'))

import pytest

from Solution3069_DistributeElementsIntoTwoArraysI_Approach2 import Solution3069_DistributeElementsIntoTwoArraysI_Approach2


def test_example1():
    assert Solution3069_DistributeElementsIntoTwoArraysI_Approach2().resultArray([2, 1, 3]) == [2, 3, 1]


def test_example2():
    assert Solution3069_DistributeElementsIntoTwoArraysI_Approach2().resultArray([5, 4, 3, 8]) == [5, 3, 4, 8]
