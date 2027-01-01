/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) 
    {
       int ub=n;
       int lb=1;
       while(ub>lb)
       {
        int mid=lb+(ub-lb)/2;
        
        if(isBadVersion(mid)) ub=mid;
        if(!isBadVersion(mid)) lb=mid+1;
         
       }
       return lb;
    }
}