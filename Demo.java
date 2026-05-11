

class Demo{
    public static void main(String[] args)
    {
        int num[]={1,2,3,4,5};
        int target=5;
        int result=binarySearch(num, target,0,num.length-1);

        if(result==-1)
            System.out.println("Element not found");
        else        
            System.out.println("Element found at index: "+result);
    }
    public static int binarySearch(int[] arr, int target, int left, int right) 
    {
        while(left<=right)
        {
            int mid=(left+right)/2;
            if(arr[mid]==target)
            {
                return mid;
            }
            else if(arr[mid]<target)
            {
                return binarySearch(arr, target,mid+1, right);
            }
            else
            {
                return binarySearch(arr,target,left,mid-1);
            }
        }
        return -1;
        }
    }
