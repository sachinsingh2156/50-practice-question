# Create a function that will convert from Fahrenheit to Celsius

def celsiusToFahrenheit(n):
    f = (n * 1.8) + 32
    return round(f, 2)

def fahrenheitToCelsius(n):
    f = (n - 32) / 1.8
    return round(f, 2)

temp = float(input("Enter temperature in Celsius: "))
print("Temperature in Fahrenheit:", fahrenheitToCelsius(temp))
