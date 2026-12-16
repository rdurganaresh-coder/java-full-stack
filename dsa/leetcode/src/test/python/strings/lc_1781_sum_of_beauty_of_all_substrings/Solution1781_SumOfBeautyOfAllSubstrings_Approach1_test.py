import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1781_sum_of_beauty_of_all_substrings/python'))

import pytest

from Solution1781_SumOfBeautyOfAllSubstrings_Approach1 import Solution1781_SumOfBeautyOfAllSubstrings_Approach1


def test_example1():
    assert Solution1781_SumOfBeautyOfAllSubstrings_Approach1().beautySum('aabcb') == 5


def test_example2():
    assert Solution1781_SumOfBeautyOfAllSubstrings_Approach1().beautySum('aabcbaa') == 17
