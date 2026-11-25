numbers = [10, 20, 4, 45, 99]

# Pass 1: Find the largest number
largest = numbers[0]
for num in numbers:
  if num > largest:
    largest = num

# Pass 2: Find the largest number smaller than 'largest'
second_largest = None
for num in numbers:
  if num != largest:
    if second_largest is None or num > second_largest:
      second_largest = num

if second_largest is None:
  print("There is no second-largest element.")
else:
  print(f"Second-largest element: {second_largest}")

print(f"Second-largest element: {second_largest}")
