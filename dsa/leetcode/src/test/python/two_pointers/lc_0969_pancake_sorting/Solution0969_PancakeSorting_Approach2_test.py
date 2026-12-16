import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0969_pancake_sorting/python'))

import pytest

from Solution0969_PancakeSorting_Approach2 import Solution0969_PancakeSorting_Approach2


def test_example1():
    assert Solution0969_PancakeSorting_Approach2().pancakeSort([3, 2, 4, 1]) == [4, 2, 4, 3]


def test_example2():
    assert Solution0969_PancakeSorting_Approach2().pancakeSort([1, 2, 3]) == []
