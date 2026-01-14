package hello;

public class HelloWorld {

		String message;
		
		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		void display() {
			System.out.print(this.message);		
		}
	
}
