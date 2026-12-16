import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1985_find_the_kth_largest_integer_in_the_array/python'))

import pytest

from Solution1985_FindTheKthLargestIntegerInTheArray_Approach1 import Solution1985_FindTheKthLargestIntegerInTheArray_Approach1


def test_example1():
    assert Solution1985_FindTheKthLargestIntegerInTheArray_Approach1().kthLargestNumber(['3', '6', '7', '10'], 4) == '3'


def test_example2():
    assert Solution1985_FindTheKthLargestIntegerInTheArray_Approach1().kthLargestNumber(['2', '21', '12', '1'], 3) == '2'


def test_example3():
    assert Solution1985_FindTheKthLargestIntegerInTheArray_Approach1().kthLargestNumber(['0', '0'], 2) == '0'
