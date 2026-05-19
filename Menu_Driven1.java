import java.util.Scanner;
class Menu_Driven1{
	static void countDigits(int num)
	{
		int cnt=0;
		 while(num>0){
		 	num/=10;
		 	cnt++;
		 }
		 System.out.println("Total Number of Digits:"+cnt);

	}

	static void findFirstLast(int num)
	{
		int last=num%10;
		int first=0;
		while(num>0){
			first=num%10;
		 	num/=10;
		 }
		System.out.println("First:"+ first + "Last:"+last);
	}

	static void sumOfFirstLast(int num)
	{
		int last=num%10;
		int sum=0;
		int rem;
		while(num>0){
			rem=num%10;
		 	num/=10;
		 	sum=last+rem;
		 }
		
		System.out.println("Sum of First and Last Digits is :"+sum);
	}
		
	

	static void sumOfDigits(int num)
	{
		int last=num%10;
		int sum=0;
		while(num>0){
			int rem=num%10;
			sum=sum+rem;
		 	num/=10;
		 }
	
		System.out.println("Sum of Digits are :"+sum);
	}

	static void productOfDigits(int num)
	{
		int last=num%10;
		int prod=1;
		while(num>0){
			int rem=num%10;
			prod=prod*rem;
		 	num/=10;
		 }
	
		System.out.println("Products of Digits are :"+prod);
	}

	static void reverseNum(int num)
	{
		int rev=0;
		while(num>0){
			int rem=num%10;
			rev = rev*10+rem;
		 	num/=10;
		 }
		System.out.println("Reverse of Number:"+rev);
	}

	static void checkPalindrome(int num)
	{
		int rev=0;
		int dup=num;
		while(num>0){
			int rem=num%10;
			rev = rev*10+rem;
		 	num/=10;
		 }
		if(num==dup)
			System.out.println("Number is Palindrome");
		else 
			System.out.println("Number is not Palindrome");
		
	}

	static void findFact(int num)
	{
		if(num==1 || num==0)
		{
			System.out.println("Factorial:"+ 1);
			return;
		}
		int fact=1;
		for(int i=num;i>=1;i--){
			fact = fact*i;
		}
		System.out.print("Factorial of number:"+fact);
	}

	static void findFactors(int num)
	{
		System.out.print("Factors:");
		for(int i=1;i<=num;i++){
			if(num%i==0)
			System.out.println(i);
		}
		
	}





	public static void main(String[] args)
	{
		int num,choice;
		Scanner scanner = new Scanner(System.in);
	

		System.out.println("*****Menu*****");
		System.out.println("1.Count number of digits");
		System.out.println("2.Find first and last digit");
		System.out.println("3.Sum of first and last digit");
		System.out.println("4.Sum of digits");
		System.out.println("5.Product of digits");
		System.out.println("6.Reverse a number");
		System.out.println("7.Check palindrome");
		System.out.println("8.Find factorial");
		System.out.println("9.Find factors of a number");
		System.out.println("10.Exit");
		System.out.println("-----------------------------");

		System.out.println("Enter the choice");
		choice = scanner.nextInt();
		System.out.print("Enter the num:");
		num = scanner.nextInt();	
		

		switch(choice)
		{
		case 1 :countDigits(num);break;
		case 2:findFirstLast(num);break;
		case 3 :sumOfFirstLast(num);break;
		case 4 :sumOfDigits(num);break;
		case 5 :productOfDigits(num);break;
		case 6 :reverseNum(num);break;
		case 7 :checkPalindrome(num);break;
		case 8 : findFact(num);break;
		case 9 :findFactors(num);break;
		default:
			System.out.print("--------Exit--------");
		
		}
	}


}
