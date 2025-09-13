# Create a function that will convert from Celsius to Fahrenheit

def celsiusToFahrenheit(n):
    f = (n * 1.8) + 32
    return round(f, 2)

temp = float(input("Enter temperature in Celsius: "))
print("Temperature in Fahrenheit:", celsiusToFahrenheit(temp))
