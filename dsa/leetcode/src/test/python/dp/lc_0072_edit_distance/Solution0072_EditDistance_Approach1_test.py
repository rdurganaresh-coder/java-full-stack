import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0072_edit_distance/python'))

import pytest

from Solution0072_EditDistance_Approach1 import Solution0072_EditDistance_Approach1


def test_example1():
    assert Solution0072_EditDistance_Approach1().minDistance('horse', 'ros') == 3


def test_example2():
    assert Solution0072_EditDistance_Approach1().minDistance('intention', 'execution') == 5
