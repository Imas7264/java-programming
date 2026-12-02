import java.util.*;

class Test2
{
 public static void main(String[] args)
 {
  Solution obj = new Solution();
  int arr[] = {1,10,11,20};
  // for(int i: obj.smallerNumbersThanCurrent(arr))
  // {System.out.print(i+" ");}

  System.out.println(obj.myAtoi("21474836409"));
 }
}



class Solution
{
 public int myAtoi(String s)
 {
  int i = 0, n = s.length(), num=0, neg = -1;

  while(i<n && s.charAt(i) == ' ')
  {i++;}

  if(i<n && s.charAt(i) == '-')
  {neg = 1; i++;}
  else if(i<n && s.charAt(i) == '+')
  {i++;}

  while(i<n && s.charAt(i) == '0')
  {i++;}

  char c;
  int digit;
  while(i<n)
  {
   c = s.charAt(i);
   if(!(c>='0' && c<='9'))
   {return neg*num;}

   digit = c - '0';

   if
   (
    neg==-1 && 
    (
     num<-(Integer.MAX_VALUE/10) || 
     (num==-(Integer.MAX_VALUE/10) && digit>Integer.MAX_VALUE%10)
    )
   )
   {return Integer.MAX_VALUE;}

   if
   (
    neg==1 && 
    (
     num<(Integer.MIN_VALUE/10) || 
     (num==(Integer.MIN_VALUE/10) && digit>-(Integer.MIN_VALUE%10))
    )
   )
   {return Integer.MIN_VALUE;}

   num = num*10 - digit;
   i++;
  }

  return neg*num;
 }
}