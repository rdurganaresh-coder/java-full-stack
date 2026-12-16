import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1700_number_of_students_unable_to_eat_lunch/python'))

import pytest

from Solution1700_NumberOfStudentsUnableToEatLunch_Approach2 import Solution1700_NumberOfStudentsUnableToEatLunch_Approach2


def test_example1():
    assert Solution1700_NumberOfStudentsUnableToEatLunch_Approach2().countStudents([1, 1, 0, 0], [0, 1, 0, 1]) == 0


def test_example2():
    assert Solution1700_NumberOfStudentsUnableToEatLunch_Approach2().countStudents([1, 1, 1, 0, 0, 1], [1, 0, 0, 0, 1, 1]) == 3
