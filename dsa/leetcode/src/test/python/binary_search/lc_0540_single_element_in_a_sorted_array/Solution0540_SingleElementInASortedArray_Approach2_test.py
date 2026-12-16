import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0540_single_element_in_a_sorted_array/python'))

import pytest

from Solution0540_SingleElementInASortedArray_Approach2 import Solution0540_SingleElementInASortedArray_Approach2


def test_example1():
    assert Solution0540_SingleElementInASortedArray_Approach2().singleNonDuplicate([1, 1, 2, 3, 3, 4, 4, 8, 8]) == 2


def test_example2():
    assert Solution0540_SingleElementInASortedArray_Approach2().singleNonDuplicate([3, 3, 7, 7, 10, 11, 11]) == 10
