import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0690_employee_importance/python'))

import pytest

from Solution0690_EmployeeImportance_Approach1 import Solution0690_EmployeeImportance_Approach1


def test_example1():
    assert Solution0690_EmployeeImportance_Approach1().getImportance([[1, 5, [2, 3]], [2, 3, []], [3, 3, []]], 1) == 11


def test_example2():
    assert Solution0690_EmployeeImportance_Approach1().getImportance([[1, 2, [5]], [5, -3, []]], 5) == -3
