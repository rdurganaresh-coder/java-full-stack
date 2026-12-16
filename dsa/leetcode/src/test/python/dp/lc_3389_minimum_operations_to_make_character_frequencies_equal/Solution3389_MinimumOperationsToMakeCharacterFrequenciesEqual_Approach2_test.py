import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3389_minimum_operations_to_make_character_frequencies_equal/python'))

import pytest

from Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2 import Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2


def test_example1():
    assert Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2().makeStringGood('acab') == 1


def test_example2():
    assert Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2().makeStringGood('wddw') == 0


def test_example3():
    assert Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2().makeStringGood('aaabc') == 2
