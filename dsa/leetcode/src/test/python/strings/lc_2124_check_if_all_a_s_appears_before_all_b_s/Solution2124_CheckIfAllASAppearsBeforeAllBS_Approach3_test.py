import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2124_check_if_all_a_s_appears_before_all_b_s/python'))

import pytest

from Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3 import Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3


def test_example1():
    assert Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3().checkString('aaabbb') == True


def test_example2():
    assert Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3().checkString('abab') == False


def test_example3():
    assert Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach3().checkString('bbb') == True
