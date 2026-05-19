import java.util.Scanner;
class Menu_Driven4{

	static void rightAngleTriangle(int n){

		for(int i=1;i<=n;i++){
			for(int j =1;j<=i;j++){
				System.out.print("*");
			}
			System.out.println();
		}

	}

	static void hollowRAT(int n){
		for(int i=1;i<=n;i++){
			for(int j=1;j<=i;j++){
				
				if(i==1 ||i==n|| j==n)
				System.out.print("*");
				else 
				System.out.print(" ");
			}
			System.out.println();
		}


	}

	static void mirroredSolidRAT(int n){
		

	}

	static void mirroredHollowRAT(int n){
		for(int i=1;i<=n;i++){
			for(int sp=i;sp<n;sp++){
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++){
				System.out.print("*");
			}

			System.out.println();
		}


	}
	static void invertedHollowRAT(int n){
			for(int i=1;i<=n;i++){
			for(int sp=i;sp<n;sp++){
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++){
				if(i==1 ||i==n || j==1 || j==i)
				System.out.print("*");
				else 
				System.out.print(" ");
			}

			System.out.println();
		}



	}

	static void invertedMirroredSolidRAT(int n){

		for(int i=n;i>=1;i--){
			for(int sp=i;sp<n;sp++){
				System.out.print(" ");
			}

			for(int j=i;j>=1;j--){
				System.out.print("*");
			}
			System.out.println();
		}

	}

	static void invertedMirroredHollowRAT(int n){
		for(int i=n;i>=1;i--){
			for(int sp=i;sp<n;sp++){
				System.out.print(" ");
			}

			for(int j=i;j>=1;j--){
				if(i==1 ||i==n || j==1 || j==i)
				System.out.print("*");
				else 
				System.out.print(" ");
			}
			System.out.println();
		}



	}


	public static void main(String[] args) {

		System.out.println("1.Right Angle Triangle");
		System.out.println("2.HolloW Right Angle Triangle");
		System.out.println("3.Mirrored Solid Right Angle Triangle");
		System.out.println("4.Inverted Solid Right Triangle");
		System.out.println("5.Inverted Hollow Right Triangle");
		System.out.println("6.Inverted Mirrored Solid Triangle");
		System.out.println("7.Inverted Mirrored Hollow Triangle");

		int num,choice;
		Scanner scanner  = new Scanner(System.in);
		System.out.println("Enter the choice:");
		choice = scanner.nextInt();

		System.out.println("Enter the size:");
		num = scanner.nextInt();

		switch(choice)
		{
		case 1 :rightAngleTriangle(num);break;
		case 2 :hollowRAT(num);break;
		case 3 :mirroredSolidRAT(num);break;
		case 4 :mirroredHollowRAT(num);break;
		case 5 :invertedHollowRAT(num);break;
		case 6:invertedMirroredSolidRAT(num);break;
		case 7 :invertedMirroredHollowRAT(num);break;

		default :System.out.println("Enter the valid choice!!!!");break;
		}
		
	}
}