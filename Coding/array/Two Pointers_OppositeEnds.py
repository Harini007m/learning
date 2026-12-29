def max_area(height):
    left, right = 0, len(height) - 1
    best = 0

    while left < right:
        width = right - left
        h = min(height[left], height[right])
        best = max(best, width * h)

        if height[left] < height[right]:
            left += 1
        else:
            right -= 1

    return best

print(max_area([1, 8, 6, 2, 5, 4, 8, 3, 7]))  # 49
