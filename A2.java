public class A2{

	public static void main(String[] args) {
		String firstName = args[0].toLowerCase().replace('ö', 'o').replace('ä', 'a').replace('å', 'a');
		String lastName = args[1].toLowerCase().replace('ö', 'o').replace('ä', 'a').replace('å', 'a');
		String admissionYear = args[2].toLowerCase();
		String firstName3 = "";
		String lastName3 = "";
		String admissionYear3 = "";
		// Modify and complete the following code
		if(firstName.length() < 3 || lastName.length() < 3 || admissionYear.length() != 4){
			System.out.println("Write at least 3 letters for first and last name, have a 4 digit admission year"); 
			System.exit(1);
		}

		for(int i=0; i < 3; i++){
			firstName3 += firstName.charAt(i);
		}

		for(int i=0; i < 3; i++){
			lastName3 += lastName.charAt(i);
		}

		for(int i=2; i < 4 ; i++){
			admissionYear3 += admissionYear.charAt(i);
		}

		String userName = firstName3 + lastName3 + admissionYear3;
		String email = userName + "@student.hh.se";

		// WARNING! Do not change these lines. Use exactly these strings as your output.

		System.out.println("Username: " + userName);
		System.out.println("E-mail: " + email);
	}
}
