class Solution {
    public void lcm(int a[], int b[]){
        if(a[0]==0 || b[0]==0) return;
        if(a[0]>=b[0]){
            a[0] = a[0]%b[0];
            lcm(b, a);
        }
        else{
            b[0] = b[0]%a[0];
            lcm(a, b);
        }
        return;
    }
    public boolean canMeasureWater(int x, int y, int target) {
        int a[] = new int[1];
        int b[] = new int[1];
        if(x+y<target) return false;
        a[0] = x<y? x: y;
        b[0] = x>y? x: y;
        lcm(a, b);
        int ans = (a[0]==0)? b[0]: a[0];
        if(target%ans==0) return true;
        return false;
    }
}