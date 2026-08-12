
public class Book {
	private String Book_name;
	private String Due_Date;
	private boolean check;
	
	public Book() {
		Book_name = "Unknown Book";
		Due_Date = "Date";
	}
	public Book(String Book_name, String Due_Date) {
		this.Book_name = Book_name;
		this.Due_Date = Due_Date;
	}
	public String getbook() {
		return Book_name;
	}
	public String getDate() {
		return Due_Date;
}
	public boolean getCheck() {
		return check;
	}
	public void Check_Out(Book checks) {
		check = true;
	}

	public void Check_book(Member member) {
		System.out.println(member.getMember() + " Checks Out: " + Book_name);
	}
	public void Display_1() {
		if (check) {
			System.out.println(Book_name + " | Date Due on: " + Due_Date + "| Checked Out");	
		}

		else {
			System.out.println(Book_name + " | Date Due on: " + Due_Date + "| Not Checked Out");		
		}
}
}