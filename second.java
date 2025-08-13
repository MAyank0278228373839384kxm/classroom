package google_classroom_java;

public class second {
    public static boolean check(char a){
        return (a=='a'||a=='e'||a=='i'||a=='o'||a=='u');
    }
    public static void main(String[] args) {
        char a='b';
        System.out.println(check(a));
    }
}
