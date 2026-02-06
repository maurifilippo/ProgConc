import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        
         Atleta a1 = new Atleta("Antonio");
         Atleta a2 = new Atleta("Giovanni");

         a1.start();
         a2.start();


         // chi chiama join fino a quando non finisce non fa il main
        try {
            Thread.sleep(2000);
            boolean r=new Random().nextBoolean();
            if (r){
                a1.interrupt();
            }else{
                a2.interrupt();
            }

            a1.join();
            a2.join();


            System.out.println(a1.getName() + ": " + a1.risultatoGara());
            System.out.println(a2.getName() + ": " + a2.risultatoGara());
        } catch (InterruptedException c){

        }
    }
}