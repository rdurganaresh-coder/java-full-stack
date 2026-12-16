import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2798_number_of_employees_who_met_the_target/python'))

import pytest

from Solution2798_NumberOfEmployeesWhoMetTheTarget import Solution2798_NumberOfEmployeesWhoMetTheTarget


def test_example1():
    assert Solution2798_NumberOfEmployeesWhoMetTheTarget().numberOfEmployeesWhoMetTarget([0, 1, 2, 3, 4], 2) == 3


def test_example2():
    assert Solution2798_NumberOfEmployeesWhoMetTheTarget().numberOfEmployeesWhoMetTarget([5, 1, 4, 2, 2], 6) == 0
