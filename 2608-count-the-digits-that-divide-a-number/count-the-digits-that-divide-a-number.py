class Solution:
    def countDigits(self, num: int) -> int:
        ans = 0
        a = num

        while num > 0:
            b = num % 10

            if b != 0 and a % b == 0:
                ans += 1

            num = num // 10

        return ans