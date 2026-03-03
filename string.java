public class string {
    /**
     * @param args
     */
    public static void main(String[] args) {
        // String name="ALex";
        // System.out.println(name);
        // String c=new String("Ram");
        // String d=new String("Ram");
        // System.out.println(c==d);
        // String x="ram";
        // String y="ram";
        // System.out.println(x==y);


        // String name="Ram";
        // int length=name.length();
        // // char c =name.charAt(5);
        
        // System.out.println(length);
        // // System.out.println(c);
        // String name2="ram";
        // System.out.println(name.equals(name2));

        String x1="Ram Janki";
        String x2="car";
        int i =x1.compareTo(x2);
        System.out.println(i);
        String subString=x1.substring(1,x1.length());
        System.out.println(subString);
        System.out.println(x1.toUpperCase());
        System.out.println(x1.toLowerCase());
        String newName=x1.replace("Ram", "HEEM");
        
        System.out.println(newName);
        System.out.println(x1.startsWith( x1, 'H'));
        System.out.println(x2.isEmpty());



        int a=10;
        String s=String.valueOf(a);
        System.out.println(s.getClass());
        








    }
}

