import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0414_third_maximum_number/python'))

import pytest

from Solution0414_ThirdMaximumNumber_Approach1 import Solution0414_ThirdMaximumNumber_Approach1


def test_example1():
    assert Solution0414_ThirdMaximumNumber_Approach1().thirdMax([3, 2, 1]) == 1


def test_example2():
    assert Solution0414_ThirdMaximumNumber_Approach1().thirdMax([1, 2]) == 2


def test_example3():
    assert Solution0414_ThirdMaximumNumber_Approach1().thirdMax([2, 2, 3, 1]) == 1
