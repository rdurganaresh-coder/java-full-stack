import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2016_maximum_difference_between_increasing_elements/python'))

import pytest

from Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2 import Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2


def test_example1():
    assert Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2().maximumDifference([7, 1, 5, 4]) == 4


def test_example2():
    assert Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2().maximumDifference([9, 4, 3, 2]) == -1


def test_example3():
    assert Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2().maximumDifference([1, 5, 2, 10]) == 9
