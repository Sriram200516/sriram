import java.util.Scanner;
public class placement {

    public static void main(String[] args) {
        int count;
        String companyname;
        double salarypackage;
        Scanner sc=new Scanner(System.in);

        System.out.println("company name:");
        companyname= sc.nextLine();

        System.out.println("count:");
        count= sc.nextInt();

        System.out.println("salary package:");
        salarypackage= sc.nextDouble();

        System.out.println("company name:" +companyname);
        System.out.println("count:" +count);
        System.out.println("salary package:" +salarypackage);


        if(salarypackage>=7.5){
            System.out.println("3 rounds");
        }
        else{
            System.out.println("2 rounds");
        }




    }
}