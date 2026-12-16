import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2003_smallest_missing_genetic_value_in_each_subtree/python'))

import pytest

from Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3 import Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3


def test_example1():
    assert Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3().smallestMissingValueSubtree([-1, 0, 0, 2], [1, 2, 3, 4]) == [5, 1, 1, 1]


def test_example2():
    assert Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3().smallestMissingValueSubtree([-1, 0, 1, 0, 3, 3], [5, 4, 6, 2, 1, 3]) == [7, 1, 1, 4, 2, 1]


def test_example3():
    assert Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3().smallestMissingValueSubtree([-1, 2, 3, 0, 2, 4, 1], [2, 3, 4, 5, 6, 7, 8]) == [1, 1, 1, 1, 1, 1, 1]
