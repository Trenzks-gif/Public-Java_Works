
public class Main {

	public static void main(String[] args) {
		
		System.out.println("+==================================+");
		System.out.println("|======Library Checkout System=====|");
		System.out.println("+==================================+");
		Book Fantasy_Book = new Book("The Witcher", "24/10/2026");
		Librarian librarian = new Librarian("Lee");
		Member member = new Member("Harvey");

	
		 System.out.println("Before Checkout:");
	        Fantasy_Book.Display_1();
	        
			System.out.println("+==================================+");
			
		librarian.Checkout(Fantasy_Book, member);
		System.out.println("+==================================+");
		
        System.out.println("After Checkout:");
        Fantasy_Book.Display_1();
		System.out.println("+==================================+");
	}

}
