import java.util.Scanner;
public class Main {
    String name;
    void userProfile(){

        Scanner in = new Scanner(System.in);
        System.out.print("Please enter your name : ");
        String Name = in.nextLine();
        System.out.print("please enter your age ");
        int age = in.nextInt();
        System.out.println("Hello user, mr : "+Name);
        System.out.println("Your age is : "+age+" Years.");
    }
    public static void main(String[] args){
        int i,j,k,move;
        Scanner in = new Scanner(System.in);
        Main n1 = new Main();
        n1.userProfile();
        System.out.println("\nPlease press '7' to enter in game");
        while(true){
            move = in.nextInt();
            if (move == 7){
                System.out.println("Loading game..........");
            }else{
//                System.out.println("Plese press '7' to enter in game.");
                for(i = 0; i<1; i++){
                    System.out.println("\n------------------Enter '7'.-----------------------");
                    move = in.nextInt();
                    if (move == 7){
                        System.out.println("we are coming.....");
                        return;
                    }else{
                        System.out.println("Please try again !");
                    }
                    for(j = 0; j<1; j++){
                        System.out.println("\n----------------------Hey baby i've said enter '7'.----------------------");
                        move = in.nextInt();
                        if (move == 7) {
                            System.out.println("Here we go , Babyyyyy");
                            return;
                        }else{
                            System.out.println("Enter 7 to proceed into the game !");
                        }
                        for(k=0; k<1; k++){
                            System.out.println("\n------------------------Rey mahawirwa wala hum bole enter '7'.-------------");
                            move = in.nextInt();
                            if(move == 7){
                                System.out.println("Jay mahakal....");
                                return;
                            }else{
                                System.out.println("Are you not understanding motherf*cker , i've said enter 'seeeeeeeveeeeeennnnnnnn'.");
                            }
                        }
                    }
                }
                continue;
            }
            return;
        }
    }
}