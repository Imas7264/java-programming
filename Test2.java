import java.util.*;

class Test2
{
 public static void main(String[] args)
 {
  Solution obj = new Solution();
  int arr[] = {1,10,11,20};
  // for(int i: obj.smallerNumbersThanCurrent(arr))
  // {System.out.print(i+" ");}

  System.out.println(obj1.returnMin(arr.length, 4, arr));
  System.out.println(obj.returnMin(arr.length, 4, arr));
 }
}



class Solution extends Test, Test2
{
 static int a;

 int returnMin(int n, int c, int arr[])
 {
  int b = a;
  int l = 0, h = n-1;
  int d = arr[h]-arr[l], placed = 1, prev = 0;
  boolean allPlaced = false;

  while(!allPlaced)
  {
   for(int i=1; i<n; i++)
   {
    if(arr[i]-arr[prev] >= d)
    {placed++; prev=i;}

    if(placed==c && i==n)
    {break;}
   }

   if()
  }

  return min;
 }
}