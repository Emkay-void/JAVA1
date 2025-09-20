import java.util.Scanner;

public class BinaryDecimalConverter {
    
    public static int binToDec(String bin) {
        int dec = 0;
        for (int i = 0; i < bin.length(); i++) {
            if (bin.charAt(bin.length()-1-i) == '1') {
                dec += Math.pow(2, i);
            }
        }
        return dec;
    }
    
    public static String decToBin(int dec) {
        if (dec == 0) return "0";
        StringBuilder bin = new StringBuilder();
        while (dec > 0) {
            bin.insert(0, dec % 2);
            dec /= 2;
        }
        return bin.toString();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        System.out.println("Binary-Decimal Converter");
        
        do {
            System.out.println("\n1. Binary to Decimal\n2. Decimal to Binary\n3. Exit");
            System.out.print("Choose: ");
            choice = scanner.nextInt();
            
            if (choice == 1) {
                System.out.print("Enter binary: ");
                String bin = scanner.next();
                System.out.println("Decimal: " + binToDec(bin));
            } else if (choice == 2) {
                System.out.print("Enter decimal: ");
                int dec = scanner.nextInt();
                System.out.println("Binary: " + decToBin(dec));
            }
        } while (choice != 3);
        
        scanner.close();
    }
}