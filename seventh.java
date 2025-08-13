package google_classroom_java;
class prime{
    int number;
    public prime(int n){
        this.number=n;
    }
    public boolean check(){
        for(int i=2;i<=number/2;i++){
            if(number%i==0){
                return false;
            }
        }
        return true;
    }
}
public class seventh {
    public static void main(String[] args) {
        prime p= new prime(21);
        System.out.println(p.check());
    }
}
