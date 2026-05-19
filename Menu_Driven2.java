import java.util.Scanner;
class Menu_Driven2
{
	

		static void findLastDig(int num)
		{
			int last = num%10;
			System.out.println("Last Digit:"+last);
		}
		static void findSecondLast(int num)
		{
			num=num/10;
			int Secondlast = num%10;
			System.out.println("Second Last Digit:"+Secondlast);
		}
		static void findFirstDig(int num)
		{
			int rem;
			while(num>0)
			{
				rem = num%10;
				num/=10;
			}
			System.out.println("First Digit :"+ rem);
		}

		static void findSecondFromLeft(int num)
		{   int rem;
			while(num>10)
			{
			rem = num%10;
			num/=10;
			}
			
		System.out.println("Second Digit from left:" + rem);
		}

		static void ShiftFirstDigtoLast(int num)
		{

		}

		static void shiftLastdigtoFirst(int num)
		{

		}

		static void appendNumbers()
		{
		
		}

	public static void main(String[] args) 
	{
		int num,choice;
		Scanner scanner = new Scanner(System.in);
		System.out.println("*****Menu*****");
		System.out.println("1.Find last digit");
		System.out.println("2.Find second last digit");
		System.out.println("3.Find first digit");
		System.out.println("4.Find second digit from left");
		System.out.println("5.Shift first digit to last");
		System.out.println("6. Shift last digit to first");
		System.out.println("7.Append one number to another");
		System.out.println("8.Exit");
		System.out.println("-----------------------------");

		System.out.println("Enter the choice");
		choice = scanner.nextInt();
		System.out.print("Enter the num:");
		num = scanner.nextInt();	
		

		switch(choice)
		{
		case 1 :findLastDig(num);break;
		case 2:findSecondLast(num);break;
		case 3 :findFirstDig(num);break;
		case 4 :findSecondFromLeft(num);break;
		case 5 :ShiftFirstDigtoLast(num);break;
		case 6 :shiftLastdigtoFirst(num);break;
		case 7 :appendNumbers();break;
		default:
			System.out.print("--------Exit--------");
		
		}
	}
}

