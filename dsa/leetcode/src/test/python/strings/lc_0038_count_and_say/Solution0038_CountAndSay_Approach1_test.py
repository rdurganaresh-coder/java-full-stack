import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0038_count_and_say/python'))

import pytest

from Solution0038_CountAndSay_Approach1 import Solution0038_CountAndSay_Approach1


def test_example1():
    assert Solution0038_CountAndSay_Approach1().countAndSay(4) == '1211'


def test_example2():
    assert Solution0038_CountAndSay_Approach1().countAndSay(1) == '1'
