import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0526_beautiful_arrangement/python'))

import pytest

from Solution0526_BeautifulArrangement_Approach2 import Solution0526_BeautifulArrangement_Approach2


def test_example1():
    assert Solution0526_BeautifulArrangement_Approach2().countArrangement(2) == 2


def test_example2():
    assert Solution0526_BeautifulArrangement_Approach2().countArrangement(1) == 1
