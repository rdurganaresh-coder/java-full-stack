import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1389_create_target_array_in_the_given_order/python'))

import pytest

from Solution1389_CreateTargetArrayInTheGivenOrder import Solution1389_CreateTargetArrayInTheGivenOrder


def test_example1():
    assert Solution1389_CreateTargetArrayInTheGivenOrder().createTargetArray([0, 1, 2, 3, 4], [0, 1, 2, 2, 1]) == [0, 4, 1, 3, 2]


def test_example2():
    assert Solution1389_CreateTargetArrayInTheGivenOrder().createTargetArray([1, 2, 3, 4, 0], [0, 1, 2, 3, 0]) == [0, 1, 2, 3, 4]


def test_example3():
    assert Solution1389_CreateTargetArrayInTheGivenOrder().createTargetArray([1], [0]) == [1]
