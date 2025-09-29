//Name of the file: AshesiHealthKiosk
//Author: Rydwan Elvis da Silva
//Date: 29/9/2025
//Purpose: Lab-2
import java.util.Scanner;
public class AshesiHealthKiosk {
    public static void main(String[] args){
        System.out.println("Welcome to the Ashesi Health Kiosk");
        //Task 1
        Scanner input= new Scanner(System.in);
        System.out.println("Enter service code (P/L/T/C): ");
        char service = input.next().charAt(0);
        char upperService = Character.toUpperCase(service);
        int option = 0;
        switch (upperService) {
            case 'P':
                System.out.println("Go to: Pharmacy desk");
                break;
            case 'L':
                System.out.println("Go to: Lab desk");
                break;
            case 'T':
                System.out.println("Go to: Triage desk");
                System.out.println("Choose an option: 1 for BMI, 2 for Dosage round up, 3 for simple trig helper");
                option = input.nextInt();
                break;
            case 'C':
                System.out.println("Go to: Counselling desk");
                break;
            default:
                System.out.println("Invalid service code");
        }
        //task2
        double bmi=0;
        if (upperService =='T'){
            switch (option) {
                case 1:
                    System.out.println("Enter weight(kg): ");
                    double weight=input.nextDouble();
                    System.out.println("Enter height(meters): ");
                    double height = input.nextDouble();
                    bmi= Math.round(weight/Math.pow(height, 2)*10)/10.0;
                    System.out.println("BMI: "+ bmi);
                    if (bmi<18.5){
                        System.out.println("Category: underweight");
                    } else if(bmi>=18.5 && bmi<=24.9) {
                        System.out.println("Category: Normal");
                    } else if (bmi >= 25.0 && bmi <= 29.9) {
                        System.out.println("Category: Overweight");
                    } else {
                        System.out.println("Category: Obese");
                    }
                    break;
                case 2:
                    System.out.println("Enter required dosage(mg): ");
                    double dosage=input.nextDouble();
                    double numOfTablets=Math.ceil(dosage/250);
                    int tablets=(int) numOfTablets;
                    System.out.println("The number of tablets is: "+tablets);
                    break;
                case 3:
                    System.out.println("Enter an angle in degrees: ");
                    double angle=input.nextDouble();
                    double angleSin = Math.round(Math.sin(angle)*1000)/1000.0;
                    double angleCos = Math.round(Math.cos(angle)*1000)/1000.0;
                    System.out.println("The sin of the angle is: "+ angleSin);
                    System.out.println("The cos of the angle is: "+angleCos);
                    break;
                default:
                    System.out.println(" ");
                    break;
            }
        }
        //task 3
        char rch=Character.toUpperCase((char)('a'+ Math.random()*26));
        int a=(int)(3+Math.random()*7);
        int b=(int)(3+Math.random()*7);
        int c=(int)(3+Math.random()*7);
        int d=(int)(3+Math.random()*7);
        String id=""+ rch + a + b + c + d;
        System.out.println("ID: "+ id);

        String idCondition="";
        if (id.length()!=5){
            System.out.println("Invalid length");
        }else{
             idCondition ="ID OK";
        }if (!Character.isLetter(id.charAt(0))){
            System.out.println("First character must be a letter");
            idCondition=" ";
        }else{
            idCondition ="ID OK";
        }
        boolean isaDigit = false;
        for(int i = 1; i < 5; i++){
            if (Character.isDigit(id.charAt(i))){
               isaDigit = true;
            }else{
                isaDigit = false;
            }
        }
        if (isaDigit){
            idCondition ="ID OK";
        }else{
            idCondition=" ";
            System.out.println("Invalid: last 4 must be digits");
        }
        if(idCondition=="ID OK"){
            System.out.println(idCondition);
        }

        //Task 4
        System.out.print("Enter your name: ");
        char baseCode = input.next().charAt(0);
        char baseCodeUpper= Character.toUpperCase(baseCode);
        char shiftedLetter= (char) ('A'+(baseCodeUpper - 'A'+2) % 26);
        int metric =(int) bmi;
        String code=""+shiftedLetter+c+d+"-"+metric;
        System.out.println(code);

        //task 5
        switch (upperService) {
            case 'P':
                System.out.println("Summary:PHARMACY|ID="+id+"|Code="+code);
                break;
            case 'L':
                System.out.println("Summary:LAB|ID="+id+"|Code="+code);
                break;
            case 'T':
                System.out.println("Summary:TRIAGE|ID="+id+"|BMI="+bmi+"|Code="+code);
                break;
            case 'C':
                System.out.println("Summary:COUNSELLING|ID="+id+"|Code="+code);
                break;
            default:
                System.out.println("Invalid service code");
        }
    }
}
