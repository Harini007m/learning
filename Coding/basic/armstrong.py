num=int(input("Enter the number: "))

digit=str(num)
power=len(digit)
total=0

for d in digit:
    total+= int(d)**power

if total == num:
    print(f"{num} is an Armstrong number")
else:
    print(f"{num} is not an Armstrong number")