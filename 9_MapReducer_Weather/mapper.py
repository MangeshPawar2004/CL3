import sys

# Read input data
for line in sys.stdin:

    # Remove spaces
    line = line.strip()

    # Split data
    data = line.split(",")

    # Example format:
    # Year,Temperature

    year = data[0]
    temp = float(data[1])

    # Emit year and temperature
    print(f"{year}\t{temp}")