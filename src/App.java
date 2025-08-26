import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
    
        Scanner tb = new Scanner(System.in);
    
    float tal1 = 0;
    float tal2 = 0;
    int val;
    float svar;
while(true){

    System.out.println("""
           
    Meny
            """);
    System.out.println("1:addition");
    System.out.println("2:subtraktion");
    System.out.println("3:multiplikation");
    System.out.println("4:division");
    System.out.println("5.avsluta");
    System.out.print("val:");
    val = tb.nextInt();


    if (val == 1){
    try{ 
        System.out.print("tal 1:");
        tal1 = tb.nextInt();     
    }

    catch(Exception fel){
    System.out.println("Inte bokstav!");
    System.exit(0);
    }

    try{
        System.out.print("tal2:");
        tal2 = tb.nextInt();
    }

    catch(Exception fel){
        System.out.println("Inte bokstav!");
        System.exit(0);

    }
    svar = tal1 + tal2;
    System.out.println("Svar:" + svar);

    }
    

    if (val == 2){
        try{ 
            System.out.print("tal 1:");
            tal1 = tb.nextInt();     
        }
    
        catch(Exception fel){
        System.out.println("Inte bokstav!");
        System.exit(0);
        }
    
        try{
            System.out.print("tal2:");
            tal2 = tb.nextInt();
        }
    
        catch(Exception fel){
            System.out.println("Inte bokstav!");
            System.exit(0);
    
        }
        svar = tal1 - tal2;
        System.out.println("Svar:" + svar);
    


    }


    if (val == 3){

        try{ 
            System.out.print("tal 1:");
            tal1 = tb.nextInt();     
        }
    
        catch(Exception fel){
        System.out.println("Inte bokstav!");
        System.exit(0);
        }
    
        try{
            System.out.print("tal2:");
            tal2 = tb.nextInt();
        }
    
        catch(Exception fel){
            System.out.println("Inte bokstav!");
            System.exit(0);
    
        }
        svar = tal1 * tal2;
        System.out.println("Svar:" + svar);
    

    }

    if (val == 4){
try{ 
        System.out.print("tal 1:");
        tal1 = tb.nextInt();     
    }

    catch(Exception fel){
    System.out.println("Inte bokstav!");
    System.exit(0);
    }

    try{
        System.out.print("tal2:");
        tal2 = tb.nextInt();
    }

    catch(Exception fel){
        System.out.println("Inte bokstav!");
        System.exit(0);

    }
    svar = tal1 / tal2;
    System.out.println("Svar:" + svar);



    }

    if(val == 5){
        System.exit(0);
        break;
    }

    Thread.sleep(1000);
}
tb.close();

    }


    }

