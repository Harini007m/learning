def arr_pos(arr,target,element):
    arr.append(None)
    
    for i in range(len(arr)-1,target,-1):
        arr[i]=arr[i-1]
        
    arr[target]=element
    return arr
arr=list(map(int,input("Enter array elements:").split()))
target=int(input("Enter position: "))
element=int(input("Enter target element: "))
print(arr_pos(arr,target,element))