/*Ex No 3:
Write a program that displays a menu and prints different star (*) patterns based on the user's choice.

Menu Options
1 : Hollow Square
Print an N × N square where stars appear only on the border.
2 :Solid Rhombus
Print a solid rhombus of side N leaning to the left.
The first row has the maximum leading spaces, decreasing in each row.
3: Mirrored Rhombus
Print a solid rhombus of side N leaning to the right.
The first row has 0 leading spaces, increasing in each row.

4: Hollow Solid Rhombus

5 :Hollow Mirrored Rhombus (Extra Credit)
Print a hollow mirrored rhombus where only the border contains stars.
Exit
Terminate the program.

* * * * *
 *       *
  *       *
   *       *
    * * * * *


*/
import java.util.Scanner;
class Menu_Driven3{

	static void hollowSolid(int n)
	{
		 for(int i=1;i<=n;i++)
		 {	
		 	for(int j=1;j<=n;j++)
		 	{
		 		if(i==1 || i==n || j==1 || j==n)
		 		System.out.print("*");
		 		else 
		 		System.out.print(" ");
		 	}
		 	System.out.println();
		 }

	}

	static void solidRhombus(int n){
		for(int i=1;i<=n;i++){
			for(int sp=i;sp<n;sp++){
				System.out.print(" ");
			}
			for(int j=1;j<n;j++){
				System.out.print("*");
			}
			System.out.println();
		}


	}

    static void	mirroredRhombus(int n){
    	for(int i=1;i<=n;i++){
    		for(int sp=1;sp<i;sp++){
    			System.out.print(" ");
    		}
    		for(int j=1;j<n;j++){
    			System.out.print("*");
    		}

    		System.out.println();
    	}

    }

    static void hollowSolidRhombus(int n){

    	 for(int i=1;i<=n;i++)
		 {	for(int sp=1;sp<i;sp++)
				System.out.print(" ");
		 	for(int j=1;j<=n;j++)
		 	{
		 		if(i==1 || i==n || j==1 || j==n)
		 		System.out.print("*");
		 		else 
		 		System.out.print(" ");
		 	}
		 	System.out.println();
		 }

    }

	static void hollowMirrored(int n){

    	 for(int i=1;i<=n;i++)
		 {	for(int sp=n;sp>i;sp--)
				System.out.print(" ");
		 	for(int j=1;j<=n;j++)
		 	{
		 		if(i==1 || i==n || j==1 || j==n)
		 		System.out.print("*");
		 		else 
		 		System.out.print(" ");
		 	}
		 	System.out.println();
		 }

	}

	public static void main(String[] args) {
		System.out.println("1.Print Hollow Square");
		System.out.println("2.Print Solid Rhombus");
		System.out.println("3.Print Mirrored Rhombus Square");
		System.out.println("4.Print Hollow solid Rhombus");
		System.out.println("5.Print Hollow Mirrored Rhombus");

		int num,choice;
		Scanner scanner  = new Scanner(System.in);
		System.out.println("Enter the choice:");
		choice = scanner.nextInt();

		System.out.println("Enter the size:");
		num = scanner.nextInt();

		switch(choice)
		{
		case 1 :hollowSolid(num);break;
		case 2 :solidRhombus(num);break;
		case 3 :mirroredRhombus(num);break;
		case 4 :hollowSolidRhombus(num);break;
		case 5 :hollowMirrored(num);break;
		default :System.out.println("Enter the valid choice!!!!");break;
		}
	

	}
}