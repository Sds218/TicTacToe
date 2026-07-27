import java.util.Scanner;

public class game {
    public static void main(String args[]){
        Scanner lu = new Scanner(System.in);
        char[][] display = new char [3][3];
        for(int r=0;r < 3; r++){
            for(int col=0;col<3;col++)
            {
                display[r][col] = '-';
                System.out.print(display[r][col] + " ");

            }
 System.out.println();
        }

System.out.print("Enter row: ");
int row = lu.nextInt();


System.out.print("Enter colum: ");
int col = lu.nextInt();
 display[row][col] ='X';

    
for(int i=0;i < 3; i++)
    {
            for(int j=0;j<3;j++)
            {
                display[i][j] = '-';
                System.out.print(display[i][j] + " ");

            }
 System.out.println();
  display[row][col] ='X';
        }
 display[row][col] ='X';
        
    }
    }



