num=int(input("Enter numbers: "))
og = num
rev=0
while num>0:
    digit=num%10
    rev=rev*10+digit
    num=num//10
if og==rev:
    print("Palindrome")
else:
    print("Not a palindrome")