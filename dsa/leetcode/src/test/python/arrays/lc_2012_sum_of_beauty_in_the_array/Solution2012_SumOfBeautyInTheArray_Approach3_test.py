import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2012_sum_of_beauty_in_the_array/python'))

import pytest

from Solution2012_SumOfBeautyInTheArray_Approach3 import Solution2012_SumOfBeautyInTheArray_Approach3


def test_example1():
    assert Solution2012_SumOfBeautyInTheArray_Approach3().sumOfBeauties([1, 2, 3]) == 2


def test_example2():
    assert Solution2012_SumOfBeautyInTheArray_Approach3().sumOfBeauties([2, 4, 6, 4]) == 1


def test_example3():
    assert Solution2012_SumOfBeautyInTheArray_Approach3().sumOfBeauties([3, 2, 1]) == 0
