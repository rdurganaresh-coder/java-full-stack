import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2678_number_of_senior_citizens/python'))

import pytest

from Solution2678_NumberOfSeniorCitizens_Approach2 import Solution2678_NumberOfSeniorCitizens_Approach2


def test_example1():
    assert Solution2678_NumberOfSeniorCitizens_Approach2().countSeniors(['7868190130M7522', '5303914400F9211', '9273338290F4010']) == 2


def test_example2():
    assert Solution2678_NumberOfSeniorCitizens_Approach2().countSeniors(['1313579440F2036', '2921522980M5644']) == 0
