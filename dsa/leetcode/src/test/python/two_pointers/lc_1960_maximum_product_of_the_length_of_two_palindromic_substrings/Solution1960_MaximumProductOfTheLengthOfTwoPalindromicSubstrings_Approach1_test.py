import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1960_maximum_product_of_the_length_of_two_palindromic_substrings/python'))

import pytest

from Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1 import Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1


def test_example1():
    assert Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1().maxProduct('ababbb') == 9


def test_example2():
    assert Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1().maxProduct('zaaaxbbby') == 9
