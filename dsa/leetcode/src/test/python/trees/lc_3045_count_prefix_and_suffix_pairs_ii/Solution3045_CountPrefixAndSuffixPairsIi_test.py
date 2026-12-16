import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3045_count_prefix_and_suffix_pairs_ii/python'))

import pytest

from Solution3045_CountPrefixAndSuffixPairsIi import Solution3045_CountPrefixAndSuffixPairsIi


def test_example1():
    assert Solution3045_CountPrefixAndSuffixPairsIi().countPrefixSuffixPairs(['a', 'aba', 'ababa', 'aa']) == 4


def test_example2():
    assert Solution3045_CountPrefixAndSuffixPairsIi().countPrefixSuffixPairs(['pa', 'papa', 'ma', 'mama']) == 2


def test_example3():
    assert Solution3045_CountPrefixAndSuffixPairsIi().countPrefixSuffixPairs(['abab', 'ab']) == 0
