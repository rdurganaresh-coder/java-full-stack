import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1736_latest_time_by_replacing_hidden_digits/python'))

import pytest

from Solution1736_LatestTimeByReplacingHiddenDigits_Approach2 import Solution1736_LatestTimeByReplacingHiddenDigits_Approach2


def test_example1():
    assert Solution1736_LatestTimeByReplacingHiddenDigits_Approach2().maximumTime('2?:?0') == '23:50'


def test_example2():
    assert Solution1736_LatestTimeByReplacingHiddenDigits_Approach2().maximumTime('0?:3?') == '09:39'


def test_example3():
    assert Solution1736_LatestTimeByReplacingHiddenDigits_Approach2().maximumTime('1?:22') == '19:22'
