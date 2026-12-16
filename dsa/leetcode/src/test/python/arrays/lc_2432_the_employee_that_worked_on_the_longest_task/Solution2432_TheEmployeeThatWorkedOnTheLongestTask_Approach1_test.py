import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2432_the_employee_that_worked_on_the_longest_task/python'))

import pytest

from Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1 import Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1


def test_example1():
    assert Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1().hardestWorker(10, [[0, 3], [2, 5], [0, 9], [1, 15]]) == 1


def test_example2():
    assert Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1().hardestWorker(26, [[1, 1], [3, 7], [2, 12], [7, 17]]) == 3


def test_example3():
    assert Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1().hardestWorker(2, [[0, 10], [1, 20]]) == 0
