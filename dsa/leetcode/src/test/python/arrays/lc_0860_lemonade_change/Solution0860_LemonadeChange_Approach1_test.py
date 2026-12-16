import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0860_lemonade_change/python'))

import pytest

from Solution0860_LemonadeChange_Approach1 import Solution0860_LemonadeChange_Approach1


def test_example1():
    assert Solution0860_LemonadeChange_Approach1().lemonadeChange([5, 5, 5, 10, 20]) == True


def test_example2():
    assert Solution0860_LemonadeChange_Approach1().lemonadeChange([5, 5, 10, 10, 20]) == False
