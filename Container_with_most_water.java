public class Container_with_most_water {
    public static void main(String[] args) {
        int height[]={1,8,6,2,5,4,8,3,7};
        System.out.print(FindArea(height));
    }

    public static int FindArea(int height[]){
        int left=0;
        int right=height.length-1;
        int ans=0;
        while(left<right){
            int h=Math.min(height[left],height[right]);
            int area=h*(right-left);
            ans=Math.max(ans,area);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return ans;
    }
}
