class CellPhoneExecutor {

    public static void main(String[] args) {

        String contactName;
        long contactNo;

        contactName = "Virat Kohli";
        contactNo = CellPhone.getContactNumber(contactName);
        System.out.println("The Contact No of " + contactName + " is: " + contactNo);

        contactName = "Rakshitha";
        contactNo = CellPhone.getContactNumber(contactName);
        System.out.println("The Contact No of " + contactName + " is: " + contactNo);

        contactName = "Pappa";
        contactNo = CellPhone.getContactNumber(contactName);
        System.out.println("The Contact No of " + contactName + " is: " + contactNo);
    }
}