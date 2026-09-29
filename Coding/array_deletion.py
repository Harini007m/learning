def deletion_arr(arr,target):
    if target<0 or target>len(arr):
        return "Out of bound"
        return arr
    
    for i in range(target,len(arr)-1):
        arr[i]=arr[i+1]
        
    arr.pop()
    return arr
    
my_list=list(map(int,input("Enter array elements: ").split()))
index=int(input("Enter the index to delete: "))

print(deletion_arr(my_list,index))