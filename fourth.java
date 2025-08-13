package google_classroom_java;

class person{
    private int birthYear;
    public person(int birth){
        this.birthYear=birth;
    }
    public int getAge(){
        int currYear = 2025;
        int age = currYear-birthYear;
        return age;

    
    }
}

public class fourth {
    public static void main(String[] args) {
        person p=new person(2004);
        System.out.println("Age : "+p.getAge());
    }
}
