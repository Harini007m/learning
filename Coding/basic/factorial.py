def factorials(n):
    if n==0 or n==1:        
        return 1
    return n*factorials(n-1)
num=int(input("Enter a number: "))
print(factorials(num))
