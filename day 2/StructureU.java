public class StructureU{
public static void main(String[] args) {
    int i;
    int j;
    for(i=0;i<7;i++)
    {
        for(j=0;j<5;j++){
            if(j==0 || j==4 || i==6){
                System.out.print("*");
            }
            else{
                System.out.print(" ");
            }
            
        }
        System.out.println();
    }
      
}
}
