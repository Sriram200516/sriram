public class Heart{
public static void main(String[] args) {
    int i; 
    int j;
    for(i=0;i<5;i++)
    {
        for(j=0;j<7;j++){
            if(j==0&&i!=0&&i!=2&&i!=3&&i!=4 || j==1&&i!=1&&i!=3&&i!=4||j==2&&i!=1&&i!=2&&i!=4||j==3&&i!=0&&i!=2&&i!=3||j==4&&i!=1&&i!=2&&i!=4||j==5&&i!=1&&i!=3&&i!=4||j==6&&i!=0&&i!=2&&i!=3&&i!=4  ){
                System.out.print("❤️");
            }
            else{
                System.out.print(" ");
            }
            
        }
        System.out.println();
    }
      
}
}
