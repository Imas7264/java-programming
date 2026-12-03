import java.util.*;

class Test2
{
 public static void main(String[] args)
 {
  Solution obj = new Solution();
  int arr[] = {1,10,11,20};
  // for(int i: obj.smallerNumbersThanCurrent(arr))
  // {System.out.print(i+" ");}

  System.out.println(obj.scoreOfParentheses("()(()())"));
 }
}



class Solution
{
 public int scoreOfParentheses(String s)
 {
  int n=s.length(), ans=0, depth=1;
  char prev = '(';

  for(int i=1; i<n; i++)
  {
   if(s.charAt(i) == ')')
   {
    depth--;

    if(prev == '(')
    {ans += Math.pow(2, depth); prev = ')';}
   }
   else
   {prev='('; depth++;}
  }

  return ans;
 }
}