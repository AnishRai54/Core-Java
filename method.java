public class method {

        public static int sumOfArray(int arr[]){
            int sum=0;
            for(int i:arr){
                sum+=i;
            }

            return sum;
            
        }

        public static String upperFun(String str){
            return str.trim().toUpperCase();

        }

        public static int sum(int a ,int b){
            return a+b;
        }

    public static void main(String[] args) {

        int result=sumOfArray(new int[]{1,2,3});
        System.out.println(result);

        String res= upperFun("vipul");
        System.out.println(res);

        int ans=sum(23, 23);
        System.out.println(ans);


       
    }
}
