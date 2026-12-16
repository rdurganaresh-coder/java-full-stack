import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2234_maximum_total_beauty_of_the_gardens/python'))

import pytest

from Solution2234_MaximumTotalBeautyOfTheGardens_Approach3 import Solution2234_MaximumTotalBeautyOfTheGardens_Approach3


def test_example1():
    assert Solution2234_MaximumTotalBeautyOfTheGardens_Approach3().maximumBeauty([1, 3, 1, 1], 7, 6, 12, 1) == 14


def test_example2():
    assert Solution2234_MaximumTotalBeautyOfTheGardens_Approach3().maximumBeauty([2, 4, 5, 3], 10, 5, 2, 6) == 30
