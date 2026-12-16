import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2540_minimum_common_value/python'))

import pytest

from Solution2540_MinimumCommonValue_Approach1 import Solution2540_MinimumCommonValue_Approach1


def test_example1():
    assert Solution2540_MinimumCommonValue_Approach1().getCommon([1, 2, 3], [2, 4]) == 2


def test_example2():
    assert Solution2540_MinimumCommonValue_Approach1().getCommon([1, 2, 3, 6], [2, 3, 4, 5]) == 2
