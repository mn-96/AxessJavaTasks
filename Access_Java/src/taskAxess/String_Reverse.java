package taskAxess;

public class String_Reverse {
	
	public static void main (String[]args) {
		
		String greet = "Today is my Day";
		String[] greeting = greet.split(" ");
		for(int i=greeting.length-1; i>=0; i--) {
			System.out.print(greeting[i]+" ");
		}
		System.out.println();
		
		int[] arr = {1, 3, 5, 7, 9};
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
		
		int n = 985632;
		int rev = 0;
		
		while(n!=0) {		
			int rd = n%10;
			rev = rev*10+rd;
			n = n/10;
		}
		System.out.print(rev);
	}
}
