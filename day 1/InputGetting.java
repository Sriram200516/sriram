import java.util.Scanner;

public class InputGetting {
    public static void main(String[] args) {
        int rollno;
        String name;
        double mark;
        boolean result;

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Roll number");
        rollno = sc.nextInt();

        System.out.println("Enter Name");     
        sc.nextLine();
        name=sc.nextLine();
        

        System.out.println("Enter mark");
        mark=sc.nextDouble();

        System.out.println("Enter Result");
        result=sc.nextBoolean();
        sc.nextLine();

        System.out.println("Rollno: " +rollno);
        System.out.println(name);
        System.out.println(mark);
        
        if (mark >= 50){
            if(result==true){
           
            System.out.println("pass");
        }
        else{
            System.out.println("fail");
        }
        }
        

}
}