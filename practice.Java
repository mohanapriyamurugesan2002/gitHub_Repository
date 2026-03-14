public class practice {

static void duplicate(int[] num, int val){
    int result = 0;

    for(int i =0; i<=num.length-1; i++) {
        if(num[i]!=val){

            num[i] = result;

            result++;

        }
    }
    System.out.println(result);
}

public static void main(String[] args) {

    int[] num = {2,3,3,2};
    int val = 2;
   
duplicate(num, val);
    
}

}