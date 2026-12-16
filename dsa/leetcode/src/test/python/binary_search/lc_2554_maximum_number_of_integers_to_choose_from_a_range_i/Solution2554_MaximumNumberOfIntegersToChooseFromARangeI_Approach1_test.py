import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2554_maximum_number_of_integers_to_choose_from_a_range_i/python'))

import pytest

from Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1 import Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1


def test_example1():
    assert Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1().maxCount([1, 6, 5], 5, 6) == 2


def test_example2():
    assert Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1().maxCount([1, 2, 3, 4, 5, 6, 7], 8, 1) == 0


def test_example3():
    assert Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1().maxCount([11], 7, 50) == 7
