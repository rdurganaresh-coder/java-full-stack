import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0697_degree_of_an_array/python'))

import pytest

from Solution0697_DegreeOfAnArray_Approach2 import Solution0697_DegreeOfAnArray_Approach2


def test_example1():
    assert Solution0697_DegreeOfAnArray_Approach2().findShortestSubArray([1, 2, 2, 3, 1]) == 2


def test_example2():
    assert Solution0697_DegreeOfAnArray_Approach2().findShortestSubArray([1, 2, 2, 3, 1, 4, 2]) == 6
