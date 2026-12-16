import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3075_maximize_happiness_of_selected_children/python'))

import pytest

from Solution3075_MaximizeHappinessOfSelectedChildren_Approach1 import Solution3075_MaximizeHappinessOfSelectedChildren_Approach1


def test_example1():
    assert Solution3075_MaximizeHappinessOfSelectedChildren_Approach1().maximumHappinessSum([1, 2, 3], 2) == 4


def test_example2():
    assert Solution3075_MaximizeHappinessOfSelectedChildren_Approach1().maximumHappinessSum([1, 1, 1, 1], 2) == 1


def test_example3():
    assert Solution3075_MaximizeHappinessOfSelectedChildren_Approach1().maximumHappinessSum([2, 3, 4, 5], 1) == 5
