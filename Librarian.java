
public class Librarian {
	private String Librarian_Name;

	
	public Librarian() {
		Librarian_Name = "College Librarian";
	}
	
	public Librarian (String Librarians) {
		this.Librarian_Name = Librarians;
	}
	public String GetLibrarian() {
		return Librarian_Name;
	}
	
	public void Checkout(Book book, Member member) {
		System.out.println(Librarian_Name + " Checks out " + book.getbook() + " to " + member.getMember());
book.Check_book(member);
book.Check_Out(book);
	
}
	}

		
	

