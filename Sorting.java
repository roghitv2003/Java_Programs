class Sorting
{
    public static void mergeSort(int num[], int low, int high)
    {
        if(low<high)
        {
            int mid=(low+high)/2;
            mergeSort(num,low,mid);
            mergeSort(num,mid+1,high);
            merge(num,low,mid,high);
        }
    }
    private static void merge(int num[], int low, int mid, int high)
    {
        int n1=mid-low+1;
        int n2=high-mid;
        int left[]=new int[n1];
        int right[]=new int[n2];
        for(int i=0;i<n1;i++)
        {
            left[i]=num[low+i];
        }
        for(int j=0;j<n2;j++)
        {
            right[j]=num[mid+1+j];
        }
        int x=0,y=0,z=low;
        while(x<n1 && y<n2)
        {
            if(left[x]<=right[y])
            {
                num[z]=left[x];
                x++;
            }
            else
            {
                num[z]=right[y];
                y++;
            }
            z++;
        }
        while(x<n1)
        {
            num[z]=left[x];
            x++;
            z++;
        }
        while(y<n2)
        {
            num[z]=right[y];
            y++;
            z++;
        }
    }
    
    public static void main(String[] args)
    {
        int num[]={2,15,1,22,41,6,3}; 
        mergeSort(num, 0, num.length-1);
        for(int n: num)
        {
            System.out.print(n+" ");
        }
        
    }

    
}
