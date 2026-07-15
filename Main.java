import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("\n32 Bit Floating Point to Decimal Calculator");

        Scanner UI = new Scanner(System.in);
        boolean sign = false;
        String signA = "";
        
        boolean exponent = false;
        String exponentA = "";
        
        boolean mantissa = false;
        String mantissaA = "";
        
        boolean finalcalculation = false;
        double MantissaF = 0;
        int exponentRA = 0; // Will store the actual exponent power (FDecimal)
        

        System.out.print("Please enter your 32 bit number >> ");
        String input = UI.nextLine();

        System.out.println("Answer or comprehensive walkthrough?");
        System.out.print("A/C >> ");
        String AorC = UI.nextLine();
        
        
        if(AorC.equalsIgnoreCase("C")) {
        
            if(LengthCheck(input) == false) {
                System.out.println("ERROR");
                System.out.println("A floating point number should be 32 bits (no spaces) yours is:");
                System.out.print(input.length() + " digits long");
            } else {
                
                System.out.println("\nFloating Point Numbers are always split into 3 parts");
                System.out.println("Sign (1 bit) | Exponent (8 bits) | Mantissa (23 bits)");
                
                System.out.println("Our floating point numbers split is:");
                SplitFPN(input);
                
                sign = true;
            }
            
            if (sign == true) {
                
                System.out.println("\nSign calculation:");
                System.out.println("Sign is the first bit - if it is 0, its positive, if its 1, negative");
                System.out.println("Simple as that");
                
                String Sign = getSign(input);
                if(Sign.equals("0")) {
                    System.out.println("\nSign is >> positive");
                    signA = "positive";
                } else {
                    System.out.println("\nSign is >> negative");
                    signA = "negative";
                }
                
                exponent = true;
            }
            
            if(exponent == true) {
                
                System.out.println("\nExponent calculation:");
                System.out.println("Exponent is the 8 bits after the sign");
                System.out.println("You may notice it looks like an 8 bit binary, so what do we do?");
                System.out.println("Convert it to decimal");
                
                String Exponent = getExponent(input);
                Exponent = getRevExponent(Exponent);
                int Decimal = Bin2Dec(Exponent);
                int FDecimal = Decimal - 127;
                
                System.out.println("\nDecimal Conversion of Exponent >> " + Decimal);
                System.out.println("While working with the exponent we always assume a bias of 127, to counteract this we do:");
                System.out.println(Decimal + " - 127 = " + FDecimal);
                
                System.out.println("\nThe Final Exponent calculation is >> 2^" + FDecimal);
                exponentA = "2^" + FDecimal;
                exponentRA = FDecimal; // FIX: store FDecimal directly
                
                mantissa = true;
            }
            
            if (mantissa == true) {
                
                System.out.println("\nMantissa calculation:");
                System.out.println("Mantissa is the last 23 bits of the FPN");
                System.out.println("It is where the bulk of the number is stored so what do we do");
                System.out.println("we ALWAYS add our leading 1 and then use binary division\n");
                
                System.out.println(getMantissa(input));
                
                System.out.println("\nusually we only use the first 7 or so bits of the mantissa, rule of thumb is to stop caring about anything after the last 1\n");
                
                String UMantissa = getMantissaU(input);
                System.out.println(UMantissa);
                
                System.out.println("So we use binary division");
                BinDivision(UMantissa);
                
                System.out.println("\nSo our final mantissa is >> " + BinDivisionNUM(UMantissa));
                MantissaF = BinDivisionNUM(UMantissa);
                mantissaA = "" + MantissaF;
                
                finalcalculation = true;
            }
            
            if (finalcalculation == true) {
                
                System.out.println("Now its time for the final calculation:");
                System.out.println("we have all of our components to compute the final answer\n");
                System.out.println("1. Sign(" + signA + ")");
                System.out.println("2. Exponent(" + exponentA + ")");
                System.out.println("3. Mantissa(" + mantissaA + ")");
                
                System.out.println("the equation we use to compute the final answer is as follows:");
                System.out.println("(Mantissa) x 2^(exponent)");
                
                System.out.println("\nSo plugging in what we know:");
                System.out.println("(" + mantissaA + ")" + "x " + exponentA);
                
                double finalanswer = MantissaF * Math.pow(2, exponentRA); // FIX: Evaluates correctly now
                System.out.println("\nThe answer is: " + finalanswer);
                
                System.out.println("Dont forget the sign!");
                System.out.println("\nIf the sign is positive we leave our answer the way it is");
                System.out.println("If the sign is negative the final answer must be negative");
                
                System.out.println("\nSign is " + signA + " so:");
                
                if(signA.equals("positive")) {
                    System.out.println("we leave our answer");
                    System.out.println("\nFINAL ANSWER: " + finalanswer);
                } else {
                    System.out.println("so we make our answer negative");
                    String fnlanswer = "-" + finalanswer;
                    System.out.println("\nFINAL ANSWER " + fnlanswer);
                }
                
            }
            
        } else if (AorC.equalsIgnoreCase("A")) { // FIX: added "else if" for cleaner logic flow
            
            if(LengthCheck(input) == false) {
                System.out.println("ERROR");
                System.out.println("A floating point number should be 32 bits (no spaces) yours is:");
                System.out.print(input.length() + " digits long");
            } else {
                sign = true;
            }
            
            if (sign == true) {
                String Sign = getSign(input);
                if(Sign.equals("0")) {
                    System.out.println("\nSign is >> positive");
                    signA = "positive";
                } else {
                    System.out.println("\nSign is >> negative");
                    signA = "negative";
                }
                exponent = true;
            }
            
            if(exponent == true) {
                String Exponent = getExponent(input);
                Exponent = getRevExponent(Exponent);
                int Decimal = Bin2Dec(Exponent);
                int FDecimal = Decimal - 127;
                
                System.out.println("\nThe Final Exponent calculation is >> 2^" + FDecimal);
                exponentA = "2^" + FDecimal;
                exponentRA = FDecimal; // FIX: store FDecimal directly
                
                mantissa = true;
            }
            
            if (mantissa == true) {
                String UMantissa = getMantissaU(input);
                BinDivisionA(UMantissa);
                
                MantissaF = BinDivisionNUM(UMantissa);
                mantissaA = "" + MantissaF;
                
                finalcalculation = true;
            }
            
            if (finalcalculation == true) {
                double finalanswer = MantissaF * Math.pow(2, exponentRA); // FIX: Evaluates correctly now
                if(signA.equals("positive")) {
                    System.out.println("\nFINAL ANSWER: " + finalanswer);
                } else {
                    System.out.println("so we make our answer negative");
                    String fnlanswer = "-" + finalanswer;
                    System.out.println("\nFINAL ANSWER " + fnlanswer);
                }
            }
        }
        UI.close(); // Good practice to close scanner
    }

   
    //--Methods--
   
    public static boolean LengthCheck(String input) {
        return input.length() == 32;
    }
    
    public static void SplitFPN(String input) {
        String sign = input.substring(0,1);
        String exponent = input.substring(1,9);
        String mantissa = input.substring(9);
        
        System.out.println("Sign >> " + sign);
        System.out.println("Exponent >> " + exponent);
        System.out.println("Mantissa >> " + mantissa);
    }
    
    public static String getSign(String input) {
        return input.substring(0,1);
    }
    
    public static String getExponent(String input) {
        return input.substring(1,9);
    }
    
    public static String getRevExponent(String exponent) {
        String reverse = "";
        for(int i = exponent.length() - 1; i >= 0 ; i--) {
            char c = exponent.charAt(i);
            reverse = reverse + c;
        }
        return reverse;
    }
    
    public static int Bin2Dec(String reverse) {
        String binary = reverse;
        int index = 0;
        int total = 0;
        
        for(int i = 0 ; i < binary.length() ; i++) {
            int bit = binary.charAt(i) - '0';
            if(bit == 1) {
                total = total + (int)Math.pow(2, index);
            }
            index++; // Cleaned up so index increment happens regardless
        }
        return total;
    }
    
    public static String getMantissa(String input) {
        return input.substring(9);
    }
    
    public static String getMantissaU(String input) {
        // FIX: Safe check to make sure we don't crash if length is weird
        if (input.length() >= 16) {
            return input.substring(9, 16);
        } else {
            return input.substring(9);
        }
    }
    
    public static void BinDivision(String Mantissa) {
        int index = 1;
        double total = 0;
        int calc = 1;
        
        for(int i = 0 ; i < Mantissa.length() ; i++) {
            double bit = Mantissa.charAt(i) - '0';
            if(bit == 1) {
                double calculation = Math.pow(2, -index);
                System.out.println("Calculation " + calc + " >>> " + calculation);
                total = total + Math.pow(2, -index);
                calc++;
            }
            index++;
        }
        
        total = total + 1.0;
        System.out.println("\ndont forget our leading 1:");
        System.out.println("total: " + total);
    }
    
    public static void BinDivisionA(String Mantissa) {
        int index = 1;
        double total = 0;
        
        for(int i = 0 ; i < Mantissa.length() ; i++) {
            double bit = Mantissa.charAt(i) - '0';
            if(bit == 1) {
                total = total + Math.pow(2, -index);
            }
            index++;
        }
        
        total = total + 1.0;
        System.out.println("The Final Mantissa calculation is >> " + total);
    }
    
    public static double BinDivisionNUM(String Mantissa) {
        int index = 1;
        double total = 0;
        for(int i = 0 ; i < Mantissa.length() ; i++) {
            double bit = Mantissa.charAt(i) - '0';
            if(bit == 1) {
                total = total + Math.pow(2, -index);
            }
            index++;
        }
        total = total + 1.0;
        return total;
    }
}