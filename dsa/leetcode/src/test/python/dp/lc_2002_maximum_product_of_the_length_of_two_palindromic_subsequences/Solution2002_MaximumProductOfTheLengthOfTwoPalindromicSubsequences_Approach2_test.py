import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences/python'))

import pytest

from Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2 import Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2


def test_example1():
    assert Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2().maxProduct('leetcodecom') == 9


def test_example2():
    assert Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2().maxProduct('bb') == 1


def test_example3():
    assert Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2().maxProduct('accbcaxxcxx') == 25
