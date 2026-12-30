class Solution:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        low = 1
        high = max(piles)
        eat_rate = high

        while low <= high:
            mid = low + (high - low) // 2
            time_to_eat = 0
            for pile in piles:
                time_to_eat += math.ceil(float(pile) / mid)
            
            if time_to_eat <= h:
                eat_rate = mid
                high = mid - 1
            else:
                low = mid + 1
        
        return eat_rate