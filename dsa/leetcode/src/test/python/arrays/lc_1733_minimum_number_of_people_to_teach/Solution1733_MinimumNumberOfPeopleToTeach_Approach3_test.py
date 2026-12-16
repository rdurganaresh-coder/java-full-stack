import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1733_minimum_number_of_people_to_teach/python'))

import pytest

from Solution1733_MinimumNumberOfPeopleToTeach_Approach3 import Solution1733_MinimumNumberOfPeopleToTeach_Approach3


def test_example1():
    assert Solution1733_MinimumNumberOfPeopleToTeach_Approach3().minimumTeachings(2, [[1], [2], [1, 2]], [[1, 2], [1, 3], [2, 3]]) == 1


def test_example2():
    assert Solution1733_MinimumNumberOfPeopleToTeach_Approach3().minimumTeachings(3, [[2], [1, 3], [1, 2], [3]], [[1, 4], [1, 2], [3, 4], [2, 3]]) == 2
