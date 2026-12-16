import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2440_create_components_with_same_value/python'))

import pytest

from Solution2440_CreateComponentsWithSameValue_Approach1 import Solution2440_CreateComponentsWithSameValue_Approach1


def test_example1():
    assert Solution2440_CreateComponentsWithSameValue_Approach1().componentValue([6, 2, 2, 2, 6], [[0, 1], [1, 2], [1, 3], [3, 4]]) == 2


def test_example2():
    assert Solution2440_CreateComponentsWithSameValue_Approach1().componentValue([2], []) == 0
