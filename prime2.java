public class prime2 {
    public boolean isPrime2(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= num/2;i++) {
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        prime2 obj=new prime2();
      for(int i=1;i<=200;i++){
          if(obj.isPrime2(i)){
              System.out.println(i);
          }
      }

    }
}
