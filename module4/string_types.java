package module4;

public class string_types {
    public static void main(String[] args) {

        String s = "Hello";
        System.out.println("String: " + s+" Java");

        java.lang.StringBuilder sb = new java.lang.StringBuilder("Hello");
        sb.append(" Java");
        System.out.println("StringBuilder: " + sb);

        StringBuffer sbf = new StringBuffer("Hello");
        sbf.append(" Java");
        System.out.println("StringBuffer: " + sbf);
    }
}
