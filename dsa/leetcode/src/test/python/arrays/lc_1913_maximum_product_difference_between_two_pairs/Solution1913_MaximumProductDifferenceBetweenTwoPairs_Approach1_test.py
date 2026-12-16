import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1913_maximum_product_difference_between_two_pairs/python'))

import pytest

from Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1 import Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1


def test_example1():
    assert Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1().maxProductDifference([5, 6, 2, 7, 4]) == 34


def test_example2():
    assert Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1().maxProductDifference([4, 2, 5, 9, 7, 4, 8]) == 64
