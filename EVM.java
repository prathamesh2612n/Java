import java.util.Scanner;
class EVM{
    static int bjp, cong, aap, ss, mns, nota;
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Population : ");
        int population = sc.nextInt();

        for(int i = 1; i <= population; i++){
            System.out.println("\n **** Electronic Voting Machine ****");
            System.out.println("List of the Parties : ");
            System.out.println();
            System.out.println("1. BJP ");
            System.out.println("2. CONGRESS ");
            System.out.println("3. AAM AADMI PARTY ");
            System.out.println("4. SHIV SENA ");
            System.out.println("5. MNS ");
            System.out.println("6. NOTA ");
            System.out.println("Enter your Vote : ");
            int option = sc.nextInt();

            if(option == 1){
                bjp++;
                System.out.println("\n You have voted for BJP");
                System.out.println("ABKI BAAR 400 PAAR");
            }
            else if(option == 2){
                cong++;
                System.out.println("\n You have voted for CONGRESS");
                System.out.println("BHARAT JODO");
            }
            else if(option == 3){
                aap++;
                System.out.println("\n You have voted for AAM AADMI PARTY");
                System.out.println("AAPKA EK VOTE MUJHE AAZAD KR SAKHTA HAI");
            }
            else if(option == 4){
                mns++;
                System.out.println("\n You have voted for SHIV SENA");
                System.out.println("HUM HAIN ASLI SENA");
            }
            else if(option == 5){
                ss++;
                System.out.println("\n You have voted for MNS");
                System.out.println("Jai Maharashtra");
            }
            else if(option == 6){
                nota++;
                System.out.println("\n You have voted for NOTA");
                System.out.println("Ohh!! You are well Educated");
            }
            else{
                System.out.println("Invalid Option");
                i--;
            }
        }
        if(bjp >= cong && bjp >= aap && bjp >= ss && bjp >= mns && bjp >= nota){
            System.out.println("BJP has Won this Election by "+bjp+" votes");
        }
        else if(cong >= bjp && cong >= aap && cong >= ss && cong >= mns && cong >= nota){
            System.out.println("CONGRESS has Won this Election by "+cong+" votes");
        }
        else if(aap >= cong && aap >= bjp && aap >= ss && aap >= mns && aap >= nota){
            System.out.println("BJP has Won this Election by "+bjp+" votes");
        }
        else if(ss >= bjp && ss >= cong && ss >= aap && ss >= mns && ss >= nota){
            System.out.println("SHIV SENA has Won this Election by "+ss+" votes");
        }
        else if(mns >= bjp && mns >= cong && mns >= aap && mns >= ss && mns >= nota){
            System.out.println("MNS has Won this Election by "+mns+" votes");
        }
        else if(nota >= cong && nota >= aap && nota >= ss && nota >= mns && bjp >= bjp){
            System.out.println("NOTA has Won this Election by "+nota+" votes");
        }
        else
            System.out.println("No one has Won this Election");
    }
}