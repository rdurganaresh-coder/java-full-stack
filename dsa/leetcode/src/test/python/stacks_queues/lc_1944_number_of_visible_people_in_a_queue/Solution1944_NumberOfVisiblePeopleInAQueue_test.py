import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1944_number_of_visible_people_in_a_queue/python'))

import pytest

from Solution1944_NumberOfVisiblePeopleInAQueue import Solution1944_NumberOfVisiblePeopleInAQueue


def test_example1():
    assert Solution1944_NumberOfVisiblePeopleInAQueue().canSeePersonsCount([10, 6, 8, 5, 11, 9]) == [3, 1, 2, 1, 1, 0]


def test_example2():
    assert Solution1944_NumberOfVisiblePeopleInAQueue().canSeePersonsCount([5, 1, 2, 3, 10]) == [4, 1, 1, 1, 0]
