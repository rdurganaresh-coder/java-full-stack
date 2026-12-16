import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3042_count_prefix_and_suffix_pairs_i/python'))

import pytest

from Solution3042_CountPrefixAndSuffixPairsI_Approach3 import Solution3042_CountPrefixAndSuffixPairsI_Approach3


def test_example1():
    assert Solution3042_CountPrefixAndSuffixPairsI_Approach3().countPrefixSuffixPairs(['a', 'aba', 'ababa', 'aa']) == 4


def test_example2():
    assert Solution3042_CountPrefixAndSuffixPairsI_Approach3().countPrefixSuffixPairs(['pa', 'papa', 'ma', 'mama']) == 2


def test_example3():
    assert Solution3042_CountPrefixAndSuffixPairsI_Approach3().countPrefixSuffixPairs(['abab', 'ab']) == 0
