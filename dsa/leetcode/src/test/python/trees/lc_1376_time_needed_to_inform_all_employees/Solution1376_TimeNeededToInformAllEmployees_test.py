import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1376_time_needed_to_inform_all_employees/python'))

import pytest

from Solution1376_TimeNeededToInformAllEmployees import Solution1376_TimeNeededToInformAllEmployees


def test_example1():
    assert Solution1376_TimeNeededToInformAllEmployees().numOfMinutes(1, 0, [-1], [0]) == 0


def test_example2():
    assert Solution1376_TimeNeededToInformAllEmployees().numOfMinutes(6, 2, [2, 2, -1, 2, 2, 2], [0, 0, 1, 0, 0, 0]) == 1
