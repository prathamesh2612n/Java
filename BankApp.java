import java.util.Scanner;
import java.util.ArrayList;
class BankApp {
    static String name;//null
    static int pin; // 0
    static double balance; // 0.0
    static long contact; //0
    static final long ACCOUNT = 123_123_1234l;
    static final String IFSC_CODE = "LCF00001";
    static ArrayList<String> transaction = new ArrayList();
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        welcomeLoop: 
        //infinite loop
        for( ;  ;  ){
            System.out.println("\n **********WELCOME**********");
            System.out.println("*****LAXMI CHIT FUND*****");
            System.out.println("1. Login");
            System.out.println("2. CREATE YOUR ACCOUNT");
            System.out.println("\n Enter your Option : ");
            int opt = sc.nextInt();
            
            switch(opt){
                case 1: {
                    if(name == null){
                        System.out.println("\n CREATE YOUR ACCOUNT FIRST");
                        continue;
                    }
                    //loop runs 3 times and app terminates if cred is WRONG
                    for(int i = 1, attempt = 3; i <= 3; i++){
                        System.out.println("\n ***LOGIN***");
                        System.out.println("Contact : ");
                        long userContact = sc.nextLong();
                        System.out.println("Pin : ");
                        int userPin = sc.nextInt();
                        if(contact == userContact && pin == userPin){
                            homePage:
                            for(  ;  ;  ){
                                System.out.println("\n ***HOME PAGE***");
                                System.out.println("1. Deposite");
                                System.out.println("2. Withdraw");
                                System.out.println("3. Check Balance");
                                System.out.println("4. Transaction");
                                System.out.println("5. Logout");
                                System.out.println("\n Enter your Option : ");
                                int opt1 = sc.nextInt();
                                switch(opt1){
                                    case 1 : {
                                        System.out.println("\n ***DEPOSITE MODULE***");
                                        System.out.print("Enter your Amount : ");
                                        double depAmt = sc.nextDouble();
                                        balance += depAmt;
                                        transaction.add("Deposite : "+depAmt);
                                        System.out.println("\n AMOUNT DEPOSITED SUCCESSFULLY \n");
                                        break;
                                    }
                                    case 2 : {
                                        System.out.println("\n ***WITHDRAW MODULE***");
                                        System.out.print("Enter an Amount : ");
                                        double withDrawAmt = sc.nextDouble();
                                        System.out.print("Enter your Pin : ");
                                        int userPin1 = sc.nextInt();
                                        if(userPin1 == userPin){
                                            if(withDrawAmt <= balance){
                                                balance -= withDrawAmt;
                                                transaction.add("Withdraw :"+withDrawAmt);
                                                System.out.println("\n AMOUNT DEBITED SUCCESSFULLY");
                                            }
                                            else{
                                                System.out.println("\n INSUFFICIENT FUND\n");
                                            }
                                        }
                                        break;
                                    }
                                    case 3 : {
                                        System.out.println("\n ***CHECK Balance MODULE***\n");
                                        System.out.print("Enter your Pin : ");
                                        int userPin2 = sc.nextInt();
                                        if(userPin2 == pin){
                                            System.out.println("Your available balance is : "+balance+"Rs.");
                                        }
                                        else{
                                            System.out.println("\n INVALID PIN\n");
                                        }
                                        break;
                                    }
                                    case 4 : {
                                        System.out.println("\n ***Transactions MODULE***\n");
                                        for(String ele : transaction){
                                            System.out.println(ele);
                                        }
                                        break;
                                    }
                                    case 5 : {
                                        System.out.println("***THANK U & VISIT AGAIN***");
                                        continue welcomeLoop;
                                    }
                                    default: {
                                        System.out.println("\n INVALID OPTION\n");
                                    }
                                }
                            }
                        }
                        else{
                            System.out.println("\n INVALID CRED\n");
                            System.out.println("ATTEMPT LEFT :"+ --attempt);
                        }
                    }
                    System.out.println("\n YOUR ACCOUNT HAS BEEN BLOCKED FOR 24 HOURS \n");
                    System.exit(0); //JVM terminates
                    break;
                }
                case 2 : {
                    if (name != null){
                        System.out.println("\n ACCOUNT ALREADY EXSIST \n");
                        continue welcomeLoop;
                    }
                    System.out.println("***ACCOUNT CREATION***");
                    System.out.print("Name : ");
                    name = new Scanner(System.in).nextLine();
                    System.out.print("Pin : ");
                    pin = sc.nextInt();
                    System.out.print("Contact : ");
                    contact = sc.nextLong();
                    System.out.print("Balance : ");
                    balance = sc.nextDouble();
                    transaction.add("Deposit (Creation) : "+balance);
                    System.out.println("\n ACCOUNT CREATED SUCCESSFULLY \n");
                    break;
                }
                default :{
                    System.out.println("\n INVALID OPTION");
                }
            }
        }
    }
}
