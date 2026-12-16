import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0202_happy_number/python'))

import pytest

from Solution0202_HappyNumber_Approach3 import Solution0202_HappyNumber_Approach3


def test_example1():
    assert Solution0202_HappyNumber_Approach3().isHappy(19) == True


def test_example2():
    assert Solution0202_HappyNumber_Approach3().isHappy(2) == False
