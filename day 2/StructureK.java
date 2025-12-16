public class StructureK{
public static void main(String[] args) {
    int i;
    int j;
    for(i=0;i<7;i++)
    {
        for(j=0;j<5;j++){
            if(j==0||j==3&&i!=1&&i!=2&&i!=3&&i!=4&&i!=5||j==2&&i!=0&&i!=2&&i!=3&&i!=4&&i!=6||j==1&&i!=0&&i!=1&&i!=3&&i!=5&&i!=6){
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
