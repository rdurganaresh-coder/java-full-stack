import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0811_subdomain_visit_count/python'))

import pytest

from Solution0811_SubdomainVisitCount import Solution0811_SubdomainVisitCount


def test_example1():
    assert sorted(map(repr, Solution0811_SubdomainVisitCount().subdomainVisits(['9001 discuss.leetcode.com']))) == sorted(map(repr, ['9001 leetcode.com', '9001 discuss.leetcode.com', '9001 com']))


def test_example2():
    assert sorted(map(repr, Solution0811_SubdomainVisitCount().subdomainVisits(['900 google.mail.com', '50 yahoo.com', '1 intel.mail.com', '5 wiki.org']))) == sorted(map(repr, ['901 mail.com', '50 yahoo.com', '900 google.mail.com', '5 wiki.org', '5 org', '1 intel.mail.com', '951 com']))
