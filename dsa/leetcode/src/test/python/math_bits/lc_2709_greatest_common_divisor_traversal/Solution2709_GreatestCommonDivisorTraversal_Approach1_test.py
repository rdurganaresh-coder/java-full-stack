import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2709_greatest_common_divisor_traversal/python'))

import pytest

from Solution2709_GreatestCommonDivisorTraversal_Approach1 import Solution2709_GreatestCommonDivisorTraversal_Approach1


def test_example1():
    assert Solution2709_GreatestCommonDivisorTraversal_Approach1().canTraverseAllPairs([2, 3, 6]) == True


def test_example2():
    assert Solution2709_GreatestCommonDivisorTraversal_Approach1().canTraverseAllPairs([3, 9, 5]) == False


def test_example3():
    assert Solution2709_GreatestCommonDivisorTraversal_Approach1().canTraverseAllPairs([4, 3, 12, 8]) == True
