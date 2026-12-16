import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2717_semi_ordered_permutation/python'))

import pytest

from Solution2717_SemiOrderedPermutation import Solution2717_SemiOrderedPermutation


def test_example1():
    assert Solution2717_SemiOrderedPermutation().semiOrderedPermutation([2, 1, 4, 3]) == 2


def test_example2():
    assert Solution2717_SemiOrderedPermutation().semiOrderedPermutation([2, 4, 1, 3]) == 3


def test_example3():
    assert Solution2717_SemiOrderedPermutation().semiOrderedPermutation([1, 3, 4, 2, 5]) == 0
