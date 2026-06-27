package practice.strings;


public class Test {

    public static void main(String[] args) {
        //String Literals
        String strLiteral1 = "java";
        String strLiteral2 = "java";

        System.out.println(strLiteral1 == strLiteral2);
        System.out.println(strLiteral1.equals(strLiteral2));


        //String creation with new keyword
        String s1 = new String("java");
        String s2 = new String("java");
        //String Objects comparison
        System.out.println(s1 == s2);

        //trim strings and compare
        String beforeTrim = "        java        ";
        String afterTrim = beforeTrim.trim();
        System.out.println("[" + beforeTrim + "]");
        System.out.println("[" + afterTrim + "]");
        System.out.println(beforeTrim.equals(afterTrim));
//


        //only before  or only after
        System.out.println("[" + beforeTrim.stripLeading() + "]");
        System.out.println("[" + beforeTrim.stripTrailing() + "]");


//        //string creation using constructor

        char[] arr = {'j', 'a', 'v', 'a'};
        String strFromCharArray = new String(arr);
        System.out.println(strFromCharArray);


    }
}
