// //linear Search
// public class demo {
//     public static void main(String[] args) {
//         int a[] = { 1, 2, 3, 4, 5 };
//         int key = 12;
//         int n = a.length;
//         for (int i = 0; i < n; i++) {
//             if (a[i] == key) {
//                 System.out.print("Key is found" + a[i]);
//                 return;
//             }
//         }
//         System.out.print("Key is not Found");
//     }
// }

//binary search

public class demo
{
    public static void main(String[] args) {
        int a[]={2,4,6,8,10,12,14};
        int key=10;
        int low=0;
        int high=a.length;
        while(low<=high)
        {
            int mid=(low+high)/2;
            if(a[mid]==key)
            {
                System.out.print("The Element found at"+mid);
                return;
            }
            else if(a[mid]<key)
            {
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
    }
}