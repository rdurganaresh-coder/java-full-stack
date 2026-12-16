import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0321_create_maximum_number/python'))

import pytest

from Solution0321_CreateMaximumNumber_Approach2 import Solution0321_CreateMaximumNumber_Approach2


def test_example1():
    assert Solution0321_CreateMaximumNumber_Approach2().maxNumber([3, 4, 6, 5], [9, 1, 2, 5, 8, 3], 5) == [9, 8, 6, 5, 3]


def test_example2():
    assert Solution0321_CreateMaximumNumber_Approach2().maxNumber([6, 7], [6, 0, 4], 5) == [6, 7, 6, 0, 4]


def test_example3():
    assert Solution0321_CreateMaximumNumber_Approach2().maxNumber([3, 9], [8, 9], 3) == [9, 8, 9]
