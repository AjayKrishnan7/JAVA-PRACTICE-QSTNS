//package JavaQstns;
//
//import java.util.Scanner;
//
//public class tc {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        double a=0,b=0;
//        double result;
//        try
//        {
//            String input = scanner.nextLine().trim();
//
//            // Split the input by spaces
//            String[] s = input.split(" ");
//            if(s.length>3)
//            {
//                throw new IllegalArgumentException("Invalid operation");
//            }
//            int choice=1;
//            switch(operation)
//            {
//                case '+':
//                    result=a+b;
//
//                case '-':
//                    result=a-b;
//
//                case '*':
//                    result=a*b;
//
//                case '/':
//                    if(b==0)
//                    {
//                        throw new ArithmeticException("Div by zero not Allowed");
//                    }
//                    else {
//                        result = a / b;
//                    }
//
//                default:
//                    throw new NumberFormatException("Enter valid");
//            }
//            return result;
//        }
//        catch(IllegalArgumentException e)
//        {
//            System.out.println(e.getMessage());
//        }
//        catch(ArithmeticException e)
//        {
//            System.out.println(e.getMessage());
//        }
//        catch(NumberFormatException e)
//        {
//            System.out.println(e.getMessage());
//        }
//
//        finally {
//            scanner.close();
//        }
//    }
//}
