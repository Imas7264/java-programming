import java.util.*;

public class Test3
{
 public static void main(String[] args)
 {
  Solution obj = new Solution();
  int nums[] = {0,1,1,1,0,1,1,0,1};
  char chars[] = {'a','b'};
  System.out.println(obj.minDistance("horse", "ros"));
 }
}



class Solution
{
 public int minDistance(String word1, String word2)
 {
  int n=word1.length(), m=word2.length();
  int ed[][] = new int[n+1][m+1];

  for(int i=0; i<=n; i++)
  {ed[i][0]=i;}

  for(int j=0; j<=m; j++)
  {ed[0][j]=j;}

  for(int i=1; i<=n; i++)
  {
   for(int j=1; j<=m; j++)
   {
    if(word1.charAt(i-1) == word2.charAt(j-1))
    {ed[i][j] = ed[i-1][j-1];}
    else
    {ed[i][j] = Math.min(ed[i-1][j-1], Math.min(ed[i-1][j],ed[i][j-1]))+1;}
   }
  }

  return ed[n][m];
 }
}



// class Solution
// {
//  public int singleNumber(int[] nums)
//  {
//   int sum1=0, sum2=0;
//   for(int i : nums)
//   {sum1 = sum1^i; sum2 += i;}

//   // for(int i=0; i<nums.length; i++)
//   // {nums[i] = nums[i]sum; System.out.println(nums[i]);}

//   return sum2-sum1;
//  }
// }