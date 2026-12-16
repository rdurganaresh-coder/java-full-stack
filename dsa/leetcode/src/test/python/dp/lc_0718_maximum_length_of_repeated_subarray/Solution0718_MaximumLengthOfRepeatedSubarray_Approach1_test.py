import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0718_maximum_length_of_repeated_subarray/python'))

import pytest

from Solution0718_MaximumLengthOfRepeatedSubarray_Approach1 import Solution0718_MaximumLengthOfRepeatedSubarray_Approach1


def test_example1():
    assert Solution0718_MaximumLengthOfRepeatedSubarray_Approach1().findLength([1, 2, 3, 2, 1], [3, 2, 1, 4, 7]) == 3


def test_example2():
    assert Solution0718_MaximumLengthOfRepeatedSubarray_Approach1().findLength([0, 0, 0, 0, 0], [0, 0, 0, 0, 0]) == 5
