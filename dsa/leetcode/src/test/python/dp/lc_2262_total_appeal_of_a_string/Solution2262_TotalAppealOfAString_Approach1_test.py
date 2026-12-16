import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2262_total_appeal_of_a_string/python'))

import pytest

from Solution2262_TotalAppealOfAString_Approach1 import Solution2262_TotalAppealOfAString_Approach1


def test_example1():
    assert Solution2262_TotalAppealOfAString_Approach1().appealSum('abbca') == 28


def test_example2():
    assert Solution2262_TotalAppealOfAString_Approach1().appealSum('code') == 20
