public class prime {

    public boolean isPrime(int num) {
        int count = 0;
        int i=1;
        for (i=1;i<num; i++) {
            if (num%i==0) {
                count++;
            }
        }
        return count == 2;
    }

    public static void main(String[] args) {
        prime obj = new prime();
        System.out.println(obj.isPrime(100)?"prime":"!prime");
    }
}