import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1766_tree_of_coprimes/python'))

import pytest

from Solution1766_TreeOfCoprimes_Approach1 import Solution1766_TreeOfCoprimes_Approach1


def test_example1():
    assert Solution1766_TreeOfCoprimes_Approach1().getCoprimes([2, 3, 3, 2], [[0, 1], [1, 2], [1, 3]]) == [-1, 0, 0, 1]


def test_example2():
    assert Solution1766_TreeOfCoprimes_Approach1().getCoprimes([5, 6, 10, 2, 3, 6, 15], [[0, 1], [0, 2], [1, 3], [1, 4], [2, 5], [2, 6]]) == [-1, 0, -1, 0, 0, 0, -1]
