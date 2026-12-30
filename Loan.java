import java.util.Scanner;

public class Loan {
	static Scanner sc = new Scanner(System.in);

	double getEmployeeSalary() {
		System.out.println("Enter your Salary :");
		double Salary = sc.nextDouble();
		return Salary;

	}

	int getCibilScore() {
		System.out.println("Enter your CibilScore :");
		int CibilScore = sc.nextInt();
		return CibilScore;
	}

	double getROI() {
		double roi = 14.0;
		int CibilScore = getCibilScore();

		if (CibilScore > 800 && CibilScore <= 900) {
			System.out.println("Excellent: Strong Credit Profile, Best Loan Terms.");
			roi -= 5;
		} else if (CibilScore > 770 && CibilScore <= 800) {
			System.out.println("Very Good: High Approval Chances, Competivite Rates.");
			roi -= 4;
		} else if (CibilScore > 700 && CibilScore <= 770) {
			System.out.println("Good: Eligible for Most Loans Decent Terms.");
			roi -= 3;
		} else if (CibilScore > 600 && CibilScore <= 700) {
			System.out.println("Avarage: May Get Loans but at higher interest.");
			roi -= 1;
		} else if (CibilScore > 300 && CibilScore <= 600) {
			System.out.println("Poor: High risk loan Application often rejected.");
		} else {
			System.out.println("Invalid CibilScore !!");
		}
		return roi;
	}

	boolean isAadharValid() {
		System.out.println("Enter your AadharNumber:");
		String aadhar = sc.next();
		boolean aadharStatus = aadhar.matches("[2-9]{1}[1-9]{11}");
		return aadharStatus;

	}

	boolean isPanCardValid() {
		System.out.println("Enter your PanCard Number:");
		String pan = sc.next();
		boolean panStatus = pan.matches("[A-Z/a-z]{5}[0-9]{4}[A-Z/a-z]{1}");
		return panStatus;
	}


	boolean ismobileNumberValid() {
		System.out.println("Enter your Mobile Number:");
		String mobile = sc.next();
		boolean mobileStatus = mobile.matches("[6-9]{1}[0-9]{9}");
		return mobileStatus;
	}

}

