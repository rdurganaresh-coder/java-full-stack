import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2779_maximum_beauty_of_an_array_after_applying_operation/python'))

import pytest

from Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2 import Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2


def test_example1():
    assert Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2().maximumBeauty([4, 6, 1, 2], 2) == 3


def test_example2():
    assert Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2().maximumBeauty([1, 1, 1, 1], 10) == 4
