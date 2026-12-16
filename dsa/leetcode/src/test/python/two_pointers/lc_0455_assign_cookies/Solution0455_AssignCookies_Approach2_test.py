import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0455_assign_cookies/python'))

import pytest

from Solution0455_AssignCookies_Approach2 import Solution0455_AssignCookies_Approach2


def test_example1():
    assert Solution0455_AssignCookies_Approach2().findContentChildren([1, 2, 3], [1, 1]) == 1


def test_example2():
    assert Solution0455_AssignCookies_Approach2().findContentChildren([1, 2], [1, 2, 3]) == 2
