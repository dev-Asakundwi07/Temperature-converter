# Temperature Converter

A simple Java console application that converts temperatures between Celsius, Fahrenheit and Kelvin.

## Features

- Celsius to Fahrenheit
- Fahrenheit to Celsius
- Celsius to Kelvin
- Results shown to two decimal places
- Messages for invalid menu choices and non-numeric input

## Formulas

| Conversion | Formula |
|---|---|
| Celsius to Fahrenheit | `F = (C × 9 / 5) + 32` |
| Fahrenheit to Celsius | `C = (F − 32) × 5 / 9` |
| Celsius to Kelvin | `K = C + 273.15` |

## Requirements

- Java Development Kit (JDK) 8 or later

## How to Run

1. Save the code as `TemperatureConverter.java`.
2. Open a terminal in the same folder.
3. Compile the program:

   ```bash
   javac TemperatureConverter.java
   ```

4. Run it:

   ```bash
   java TemperatureConverter
   ```

## Example

```text
=== Temperature Converter ===
1. Celsius to Fahrenheit
2. Fahrenheit to Celsius
3. Celsius to Kelvin
Choose an option (1-3): 1
Enter the temperature: 25
25.00 °C = 77.00 °F
```

Depending on your system's regional settings, decimals may use a comma instead of a point.

## Concepts Used

- User input with `Scanner`
- `if` / `else if` statements
- Arithmetic with `double`
- Formatted output with `printf`

## Known Limitations

- Invalid input ends the program instead of asking again
- An invalid menu choice is only reported after a temperature has been entered.
- Temperatures below absolute zero are accepted.
- The program performs one conversion per run.

## Future Improvements

- Ask again after invalid input
- Add a loop for multiple conversions
- Add Kelvin to Celsius and Fahrenheit conversions

## Author

Asakundwi Mpete  
Computer Science Student at TUT
