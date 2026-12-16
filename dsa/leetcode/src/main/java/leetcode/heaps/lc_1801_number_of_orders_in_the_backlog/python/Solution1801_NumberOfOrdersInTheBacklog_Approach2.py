# Problem: Number of Orders in the Backlog
# Approach: Coordinate 2 queues simultaneously with heapq 
# Source: https://leetcode.com/problems/number-of-orders-in-the-backlog/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq
from typing import List 

class Solution1801_NumberOfOrdersInTheBacklog_Approach2:
  def getNumberOfBacklogOrders(self, orders: List[List[int]]) -> int:

      sell_queue = []
      buy_queue = []

      for el in orders:
          # print('sell', sell_queue)
          # print('bue', buy_queue)
          ### buy order 
          if el[2] == 0:
              buy_price = el[0]
              buy_amount = el[1]

              if len(sell_queue) > 0:
                  ### get possible sell orders 
                  while buy_amount > 0:
                      sell_price, sell_amount = heapq.heappop(sell_queue)
                      if sell_price <= el[0]:
                          if sell_amount <= buy_amount:
                              buy_amount = buy_amount - sell_amount
                          else:
                              heapq.heappush(sell_queue, (sell_price, sell_amount-buy_amount))
                              buy_amount = 0  
                      else:
                          heapq.heappush(sell_queue, (sell_price, sell_amount))
                          break 

                      if len(sell_queue) == 0:
                          break 

              if buy_amount > 0:
                  heapq.heappush(buy_queue,(-buy_price, buy_amount))

          ### sell order 
          if el[2] == 1:
              sell_price = el[0]
              sell_amount = el[1]

              if len(buy_queue) > 0:
                  ### get possible buy orders
                  while sell_amount > 0:
                      buy_price, buy_amount = heapq.heappop(buy_queue)
                      buy_price = -buy_price
                      if buy_price >= el[0]:
                          if buy_amount <= sell_amount :
                              sell_amount = sell_amount - buy_amount
                          else:
                              heapq.heappush(buy_queue, (-buy_price, buy_amount-sell_amount))
                              sell_amount = 0  
                      else:
                          heapq.heappush(buy_queue, (-buy_price, buy_amount))
                          break 

                      if len(buy_queue) == 0:
                          break 
              if sell_amount > 0:
                  heapq.heappush(sell_queue,(sell_price, sell_amount))

      MOD = 10**9 + 7 
      res = (sum([el[1] for el in sell_queue]) + sum([el[1] for el in buy_queue]))%MOD

      return res
