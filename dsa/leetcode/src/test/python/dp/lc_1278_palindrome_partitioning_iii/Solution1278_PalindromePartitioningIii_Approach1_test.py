import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1278_palindrome_partitioning_iii/python'))

import pytest

from Solution1278_PalindromePartitioningIii_Approach1 import Solution1278_PalindromePartitioningIii_Approach1


def test_example1():
    assert Solution1278_PalindromePartitioningIii_Approach1().palindromePartition('abc', 2) == 1


def test_example2():
    assert Solution1278_PalindromePartitioningIii_Approach1().palindromePartition('aabbc', 3) == 0


def test_example3():
    assert Solution1278_PalindromePartitioningIii_Approach1().palindromePartition('leetcode', 8) == 0
