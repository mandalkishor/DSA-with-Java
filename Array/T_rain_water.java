public class T_rain_water {
    public static int trappedrainWater(int hieght[]){
        int n=hieght.length;
        //calculate left max array
        int leftMax[]= new int[n];
    leftMax[0]=hieght[0];
    for(int i=1; i<n; i++){
        leftMax[i]=Math.max(hieght[i], leftMax[i-1]);
    }

        //calculate right max array
        int rightMax[]=new int[n];
        rightMax[n-1]=hieght[n-1];
        for(int i=n-2; i>=0;i--){
            rightMax[i]=Math.max(hieght[i], rightMax[i+1]);
        }
        int trappedwater=0;
        //loop for find minimum water level
        for(int i=0; i<n; i++){
            int waterLevel=Math.min(leftMax[i], rightMax[i]);
            trappedwater+=waterLevel - hieght[i];
        }
        return trappedwater;

    }
public static void main(String[] args) {
        int hieght[]={1,8,6,2,5,4,8,3,7};
    System.out.println(trappedrainWater(hieght));
}    
}
