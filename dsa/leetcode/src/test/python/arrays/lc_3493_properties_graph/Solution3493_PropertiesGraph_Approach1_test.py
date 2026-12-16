import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3493_properties_graph/python'))

import pytest

from Solution3493_PropertiesGraph_Approach1 import Solution3493_PropertiesGraph_Approach1


def test_example1():
    assert Solution3493_PropertiesGraph_Approach1().numberOfComponents([[1, 2], [1, 1], [3, 4], [4, 5], [5, 6], [7, 7]], 1) == 3


def test_example2():
    assert Solution3493_PropertiesGraph_Approach1().numberOfComponents([[1, 2, 3], [2, 3, 4], [4, 3, 5]], 2) == 1


def test_example3():
    assert Solution3493_PropertiesGraph_Approach1().numberOfComponents([[1, 1], [1, 1]], 2) == 2
