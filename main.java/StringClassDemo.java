public class StringClassDemo {
    public static void main(String[] args) {
        

        System.out.println(" String Builder Example");
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println("After append: "+sb);
        sb.insert(6, "java ");
        System.out.println("After insert: "+sb);
        sb.replace(6, 10, "C++");
        System.out.println("After replace: "+sb);
        sb.delete(6, 10);
        System.out.println("After delete: "+sb);
        sb.reverse();
        System.out.println("After Reverse: "+sb);
         sb.reverse();
        System.out.println("After Reverse: "+sb);
        System.out.println("to Srting: "+sb.toString());
        String name= sb.toString();

        System.out.println();
         //reusing a StringBuilder 1
        sb =new StringBuilder("Hello, java");
        System.out.println("New sb: "+sb);
        //reusing a StringBuilder 2
        sb.setLength(0);
        sb.append("ABC");
        System.out.println("After append: "+sb);

         System.out.println("\n String Builder Example");
        StringBuffer sbuf = new StringBuffer("Welcome");
        sbuf.append(" User");
        System.out.println("After append: "+sbuf);
        sbuf.insert(8, "java ");
        System.out.println("After insert: "+sbuf);
        sbuf.replace(8, 12, "Python");
        System.out.println("After replace: "+sbuf);
        sbuf.delete(8, 14);
        System.out.println("After delete: "+sbuf);
        sbuf.reverse();
        System.out.println("After Reverse: "+sbuf);
        sbuf.reverse();
        System.out.println("After Reverse: "+sbuf);

        System.out.println("to Srting: "+sbuf.toString());
        name= sbuf.toString();
       
        
    }
}
