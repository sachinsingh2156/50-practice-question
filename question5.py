# Calculate the sum of numbers from 1 to 10

a = int(input("Enter the starting number : "))
b = int(input("Enter the ending number : "))

n = 0

for i in range(a, b+1):
    n += i

print("The sum = ", n)

