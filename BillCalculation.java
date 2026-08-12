package project1;

public class BillCalculation {
	public static void main(String[]arg) {
		int mobile=20000;
		int laptop=60000;
		int shose=3000;
		int tshirt=2000;
	double bill=mobile+laptop+shose+tshirt;
	System.out.println("Bill without gst="+bill);
	double gst=bill*0.18;
	System.out.println("Gst="+gst);
	double totalbill=bill+gst;
	System.out.println("Gstbill="+totalbill);
	double discount=(totalbill>100000)?totalbill*0.10:0;
	System.out.println("Your discount="+discount);
	double finalbill=totalbill-discount;
	System.out.println("Your final bill with discount="+finalbill);
	}

}
