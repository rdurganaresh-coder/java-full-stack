import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters/python'))

import pytest

from Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1 import Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1


def test_example1():
    assert Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1().minimumBuckets('H..H') == 2


def test_example2():
    assert Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1().minimumBuckets('.H.H.') == 1


def test_example3():
    assert Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1().minimumBuckets('.HHH.') == -1
