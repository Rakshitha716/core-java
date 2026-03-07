class BillExecutor {
	
	
	public static void main(String[] airtel) {
		
		//ClassName.methodName();
		//
		
		//ClassName referenceVariable = new ClassName()
		Bill bill = new Bill();
		bill.billId = 1;
		bill.billAmount = 599.99;
		
		bill.isFinalBill = true;
		bill.isLatestBill = true;
		bill.billIssueDate = "02-03-2026";
		bill.billDueDate = "03-04-2026";
		bill.isBillOverDue = false;
		bill.billInVoiceNo = "A123";
		System.out.println("The bill Id" + bill.billId);
		System.out.println("The billAmount is " + bill.billAmount);
		System.out.println("The  " + bill.billAmount);
		
		System.out.println(bill);
		
		Bill secondBill = new Bill();
		secondBill.billId = 2;
		secondBill.billAmount = 345.90;
		secondBill.billIslatestbill = true;
	}
}