public class loop {
        static void main(){
    int arr[];
    arr=new int [5];
    int brr[] = {2,4,6};
    /*
        for(int index =0 ; index <= 0 ; index++){
        System.out.println(brr[index]);
    }
    */

    for(int val : brr){
        System.out.println(val);
    }
    }
}
