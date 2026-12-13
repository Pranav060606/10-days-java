package Day_4;
public class koko{
    public static void main(String[] args) {
        int[] arr = {30,13,11,23,20};
        int h = 5;
        int total =0;
        for(int i =0;i<arr.length;i++){
            total+=arr[i];
        }
        int speed = (total + h - 1 )/h;
        int hours;
        while(true){
            hours=0;

            for(int i= 0; i< arr.length;i++){
                hours+= (arr[i] + speed - 1)/speed;
            
            }
            if(hours<=h){
                break;
            }
            speed++;
        }
        System.out.println(speed);
        
    }
}
