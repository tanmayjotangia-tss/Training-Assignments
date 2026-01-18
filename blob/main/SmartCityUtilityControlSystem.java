
import java.util.Scanner;

public class SmartCityUtilityControlSystem {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        while (true) { 
            int user_choice=mainMenu();
            switch (user_choice) {
                case 1: electricityService();
                        // mainMenu();
                        break;

                case 2: waterService();
                        // mainMenu();
                        break;
                        
                case 3: internetService();
                        // mainMenu();
                        break;

                case 4: return;
                default:System.out.println("Invalid choice");    
            }
        }


    }

    private static int mainMenu() {
        System.out.println("Enter the type of service:\n1. Electricity Service\n2. Water Service\n3. Internet Service\n4. Exit\n\nEnter choice:");
        int main_choice = scanner.nextInt();
        return main_choice;
    }

    private static void electricityService(){
        double total_bill=0,energy_charge=0,fix_charge=0,extra_charge=0,rebate_amount=0,units_consumed=0;
        String connection_type="";
        final double domestic_fixed_charge=50;
        final double commercial_fixed_charge=150;
        final double industrial_fixed_charge=500;

        System.out.println("Select the type of connection:\n1. Domestic Connection\n2. Commercial Connection\n3. Industrial Connection\n4. Back\n\nEnter choice:");
        int sub_choice = scanner.nextInt();

        switch (sub_choice) {
            case 1:{
                System.out.println("Enter the units consumed");
                units_consumed = scanner.nextDouble();
                if (units_consumed<0) {
                    System.out.println("Enter valid units");
                        electricityService();
                }
                connection_type="Domestic Connection";
                fix_charge=domestic_fixed_charge;
                
                if(units_consumed <=100){
                    energy_charge = units_consumed*2;
                }
                else if (units_consumed<=300) {
                    energy_charge = (100*2) + ((units_consumed-100)*3);
                }
                else{
                    energy_charge+=(100*2) + (200*3) + ((units_consumed-300)*5);
                }

                if(energy_charge>2000){
                    extra_charge=energy_charge*0.10;
                }

                total_bill=energy_charge+fix_charge+extra_charge;
                // System.out.println("Connection Type:" + connection_type +"\nUnits:"+units_consumed + "\nEnergy Charge:" + energy_charge +"\nFixed Charge:" + domestic_fixed_charge +"\nExtra:"+ extra_charge + "\nTotal Bill:"+ total_bill);
                break;
            }
            case 2:{
                System.out.println("Enter the units consumed");
                units_consumed = scanner.nextInt();
                if (units_consumed<0) {
                    System.out.println("Enter valid units");
                        electricityService();
                }
                
                connection_type="Commercial Connection";
                fix_charge=commercial_fixed_charge;
                if(units_consumed<=200){
                    energy_charge = units_consumed*5;
                }
                else if (units_consumed<=500) {
                    energy_charge = (200*5) + ((units_consumed-200)*7);
                }
                else{
                    energy_charge = (200*5) + (300*7) + ((units_consumed-500)*10);
                }

                total_bill=energy_charge+commercial_fixed_charge;
                // System.out.println("Connection Type:" + connection_type +"\nUnits:"+units_consumed + "\nEnergy Charge:" + energy_charge +"\nFixed Charge:" + commercial_fixed_charge + "\nTotal Bill:"+ total_bill);
                break;
            }
            case 3:{
                System.out.println("Enter the units consumed");
                units_consumed = scanner.nextInt();
                if (units_consumed<0) {
                    System.out.println("Enter valid units");
                        electricityService();
                }

                connection_type = "Industrial Connection";
                fix_charge=industrial_fixed_charge;

                energy_charge=units_consumed*12;
                if(units_consumed>1000){
                    rebate_amount=energy_charge*0.15;
                }
                
                total_bill=energy_charge - rebate_amount + industrial_fixed_charge;
                // System.out.println("Connection Type: " + connection_type +"\nUnits:"+units_consumed + "\nEnergy Charge:" + energy_charge +"\nFixed Charge:" + industrial_fixed_charge +"\nRebate:"+ rebate + "\nTotal Bill:"+ total_bill);
                break;
            }

            case 4:{
                // mainMenu();
                return;
            }
            default:System.out.println("Invalid choice");
                    break;
                
        }System.out.println("Connection Type: " + connection_type + "\nUnits Consumed: " + units_consumed + "\nEnergy Charge: " + energy_charge + "\nFixed Charge: " + fix_charge + "\nExtra Charge: " + extra_charge + "\nRebate: " + rebate_amount + "\nTotal Bill: " + total_bill);
        electricityService();
    }

    private static void waterService(){
        System.out.println("Enter type of water usage:\n1. Residential\n2. Society\n3. Factory\n4. Back\n\nEnter choice:");
        int sub_choice=scanner.nextInt();

        double total_bill=0;
        String usage = "";
        int fix_charge=0;
        int per_person_charge=30;
        int per_tap_charge=25;
        int per_machine_charge=100;

        switch (sub_choice) {
            case 1:{
                System.out.println("Enter the number of persons");
                int persons = scanner.nextInt();
                total_bill = persons*per_person_charge;

                usage="Residential";
                fix_charge=per_person_charge;
                break;
            }
            case 2:{
                System.out.println("Enter the number of taps");
                int taps = scanner.nextInt();
                total_bill=taps*per_tap_charge;

                usage="Society";
                fix_charge=per_tap_charge;
                break;
            }
            case 3:{
                System.out.println("Enter the number of machines");
                int machines = scanner.nextInt();
                total_bill=machines*per_machine_charge;

                usage="Industrial";
                fix_charge=per_machine_charge;
               break;
            }
            case 4:{
                // mainMenu();
                return;
            }
            default:System.out.println("Invalid choice");
                    break;
        }

        if(total_bill>3000){
            total_bill*=1.08;
        }
        System.out.println("Usage Type: " + usage + "\nFix Charge per enitity: " + fix_charge +"\nTotal Water Bill: " + total_bill);
        waterService();
    }

    private static void internetService(){
        System.out.println("Enter the type of plan:\n1. Student Plan\n2. Home Plan\n3. Business Plan\n4. Back\n\nEnter choice:");
        int sub_choice = scanner.nextInt();

        double total_bill=0;
        String plan="";
        int duration=0;

        switch (sub_choice) {
            case 1:{
                plan="Student";
                System.out.println("Enter the number of duration:\n1. 1 Month\n2. 3 Months\n3. 6 Months\n\nEnter choice:");
                int plan_duration=scanner.nextInt();

            switch (plan_duration) {
                case 1:
                    total_bill = 299;
                    duration=1;
                    break;
                case 2:
                    total_bill=799;
                    duration=3;
                    break;
                case 3:
                    total_bill=1499*0.95;
                    duration=6;
                    break;
                default: System.out.println("Invalid choice");
                    break;
            }
            break;
            }
            case 2:{
                plan="Home";
                System.out.println("Enter the number of duration:\n1. 1 Month\n2. 3 Months\n3. 6 Months\n\nEnter choice:");
                int plan_duration=scanner.nextInt();

            switch (plan_duration) {
                case 1:
                    total_bill = 499;
                    duration=1;
                    break;
                case 2:
                    total_bill=1399;
                    duration=3;
                    break;
                case 3:
                    total_bill=2699*0.95;
                    duration=6;
                    break;
                default: System.out.println("Invalid choice");
                    break;
            }
            break;
            }
            case 3:{
                plan="Business";
                System.out.println("Enter the number of duration:\n1. 1 Month\n2. 3 Months\n3. 6 Months\n\nEnter choice:");
                int plan_duration=scanner.nextInt();

            switch (plan_duration) {
                case 1:
                    total_bill = 999;
                    duration=1;
                    break;
                case 2:
                    total_bill=2799;
                    duration=3;
                    break;
                case 3:
                    total_bill=5499*0.95;
                    duration=6;
                    break;
                default: System.out.println("Invalid choice");
                    break;
            }
            break;
            }
            case 4:{
                // mainMenu();
                return;
            }
            default:System.out.println("Invalid choice");
            break;
        }
        System.out.println("Plan: "+ plan + "\nDuration: " + duration + "\nTotal Bill: " + total_bill );
        internetService();
    }
}