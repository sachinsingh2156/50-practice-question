# Calculate the average of the numbers in an array of numbers

numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

total = 0

for num in numbers:
    total += num

average = total / len(numbers)
print("Average:", average)
