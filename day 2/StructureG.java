public class StructureG{
public static void main(String[] args) {
    int i; 
    int j;
    for(i=0;i<7;i++)
    {
        for(j=0;j<5;j++){
            if(j==0 || i==0 || i==6|| j==4&&i!=1&&i!=2||i==3&&j==3 ){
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

