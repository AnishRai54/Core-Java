public class recursion {

    public static int fact(int n){
        
        if(n==1){
            return n;
        }
        return n*fact(n-1);
        
    }

    public static int sumOfNumber(int n){
        if (n==1){
            return n;

        }
        return n+ sumOfNumber(n-1);
    }
    public static void main(String[] args) {
       System.out.println(fact(5)); 
       System.out.println(sumOfNumber(5));
    }
    
}

