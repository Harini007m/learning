def remove_duplicates(nums):
    if not nums:
        return 0

    slow = 0  # Tracks the index of the last unique element

    for fast in range(1, len(nums)):
        if nums[fast] != nums[slow]:
            slow += 1
            nums[slow] = nums[fast]

    return slow + 1  # Length of unique elements


nums = [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]
k = remove_duplicates(nums)
print(k)         # 5
print(nums[:k])  # [0, 1, 2, 3, 4]
