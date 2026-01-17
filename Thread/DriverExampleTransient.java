import java.io.FileOutputStream;//for creating .ser file
import java.io.ObjectOutputStream;

import java.io.FileInputStream;//for storing the data into .ser file
import java.io.ObjectInputStream;

class BankDetails implements java.io.Serializable{
    String accountHolderName;
    String address;
    long accountNumber;
    transient String upiPin;
    transient long debitCardNumber;
    transient int cvv;
    transient long adharNumber;
    String panCardNumber;
    transient long contact;

    BankDetails(String accountHolderName, String address, long accountNumber, 
    String upiPin, long debitCardNumber, int cvv, long adharNumber, 
    String panCardNumber, long contact){
        this.accountHolderName = accountHolderName;
        this.address = address;
        this.accountNumber = accountNumber;
        this.upiPin = upiPin;
        this.debitCardNumber = debitCardNumber;
        this.cvv = cvv;
        this.adharNumber = adharNumber;
        this.panCardNumber = panCardNumber;
        this.contact = contact;
    }
    public void displaybankDetails(){
        System.out.println("accountHolderName : "+accountHolderName);
        System.out.println("address : "+address);
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Upi Pin : "+upiPin);
        System.out.println("Debit Card Number : "+debitCardNumber);
        System.out.println("CVV : "+cvv);
        System.out.println("Adhar Number : "+adharNumber);
        System.out.println("Pan Card Number : "+panCardNumber);
        System.out.println("Contact : "+contact);
    }
}
class DriverExampleTransient{
    public static void main(String args[]){
        BankDetails bankDetails = new BankDetails("Prathmesh Nandanwar", 
        "JM Road, Deccan, Pune", 9875_7854_7987_5642l, "1234", 
        1234_4567_7894l, 123, 9876_6541_1234l, "ADSFE4658L", 7845621457l);
        bankDetails.displaybankDetails();

        //Serialization process
        try{
            FileOutputStream fos = new FileOutputStream("bankdetails.ser");//creating a new file      bankdetails.ser
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(bankDetails);
            System.out.println("Serialization process complete");
        }
        catch(Exception e){
            System.out.println("Something went wrong while Serialization");
        }

        //de-serialization process

        try{
            FileInputStream fis = new FileInputStream("bankdetails.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);
            BankDetails afterSer = (BankDetails)ois.readObject();
            System.out.println("de-serialization process complete");
            System.out.println("\n After Serialization object data");
            afterSer.displaybankDetails();
        }
        catch(Exception e){
            System.out.println("Something went wrong while De-serialization");
        }
    }
}