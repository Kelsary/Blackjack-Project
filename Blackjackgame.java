import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.Collections;   

public class Blackjackgame {
    static Scanner scan = new Scanner(System.in);

public static void main(String[] args) {
ArrayList<Integer> Dealer = new ArrayList<Integer>();
ArrayList<Integer> DealerINT = new ArrayList<Integer>();
ArrayList<Integer> Player = new ArrayList<Integer>();
ArrayList<Integer> PlayerINT = new ArrayList<Integer>();

int Playerscore;
int Dealerscore;
int Dealernxcard;
int Playernxcard;
// alles auf grundstellung

boolean again = true;
do { 
// rng für beide erzeugen
Dealernxcard = getcardDealer(); 
Playernxcard = getcardPlayer();

// rnbg einen  kartenwert zuweißen
Dealer.addAll(getcardvalureDealer(Dealernxcard));
Player.addAll(getcardvalurePlayer(Playernxcard));

// kartenwert zu score hinzufügen
Dealerscore = DealerscoreCal(Dealer);
Playerscore = PlayerscoreCal(Player);

Dealernxcard = getcardDealer(); 
Playernxcard = getcardPlayer();

// rnbg einen  kartenwert zuweißen
Dealer.addAll(getcardvalureDealer(Dealernxcard));
Player.addAll(getcardvalurePlayer(Playernxcard));

// kartenwert zu score hinzufügen
Dealerscore = DealerscoreCal(Dealer);
Playerscore = PlayerscoreCal(Player);



Collections.sort(Dealer);
Collections.sort(Player);
//checkt ob direkt blackjack für beide
    if (Dealer.get(Dealer.size() - 1) == 11 && Dealer.get(Dealer.size() - 2) == 10 && Dealerscore == 21 ) {
        System.out.println("Dealer hat Blackjack, du verlierst!");
        break;}
        
    else if (Player.get(Player.size() - 1) == 11 && Player.get(Player.size() - 2) == 10 && Playerscore == 21) {
        System.out.println("Du hast Blackjack, du gewinnst!");
        break;}
// checkt ob 2x asse
    else if (Playerscore > 21 && Player.get(Player.size() - 1) == 11 && Player.get(Player.size() - 2) == 11) {
        System.out.println("Das 2. Ass wird als 1 gezählt, du hast jetzt " + (Playerscore - 10) + " Punkte");
        //vorläufige lösung, nur endliche lösung
        }
    else 
        {
// spieler noch ne karte

        System.out.println("Dealer hat die Karten: " + Dealer+ " und die Augenzahl: " + Dealerscore);
        System.out.println("Du hast die Karten: " + Player + " und die Augenzahl: " + Playerscore);
        System.out.println("Möchtest du eine weitere Karte? (y/n)");
        String nextcard = scan.nextLine().toLowerCase();
        if (nextcard.equals("y")) { 
            Playernxcard = getcardPlayer();
            PlayerINT.add(Playernxcard);
            Player.addAll(getcardvalurePlayer(Playernxcard));
            Playerscore = PlayerscoreCal(Player);
            continue;}
        else {
            System.out.println("Du hast keine weitere Karte genommen.");
        }
// delaer noch ne karte
        if (Dealerscore < 17 ) {
            System.out.println("Dealer zieht eine Karte!");
            Dealernxcard = getcardDealer(); 
            DealerINT.add(Dealernxcard);
            Dealer.addAll(getcardvalureDealer(Dealernxcard));
            Dealerscore = DealerscoreCal(Dealer);
            }
        else {
//karten ziehen fertig, checkt wer gewonnen hat
            if (Dealerscore > 21) {
                System.out.println("Dealer hat überkauft, du gewinnst!");
                break;
            } else if (Playerscore < Dealerscore) {
                System.out.println("Du hast verloren!");
                break;
            } else if (Playerscore == Dealerscore) {
                System.out.println("Unentschieden!");
                break;
            } else if (Playerscore > 21) {
                System.out.println("Du hast überkauft, du verlierst!");
                break;
            } else if (Playerscore > Dealerscore) {
                System.out.println("Du hast gewonnen!");
                break;
            }
            else; {
                System.out.println("Fehler, bitte versuche es erneut.");
                break;
            }
        }
    }
System.out.println("nochmal ? y/n");
String weiter = scan.nextLine().toLowerCase();
if (weiter.equals("y")) 
    {Dealer.clear();
    Player.clear();
    DealerINT.clear();
    DealerINT.clear();

    continue;}
else {
    again = false;
    System.out.println("Du hast dich entschieden aufzuhören.");    
    System.out.println("Danke fürs Spielen!");
    break;}
        
}//do-while ende
while(again==true);


scan.close();
}//voidmain ende

public static Integer getcardDealer(){ 
Random rdn = new Random();
int newcarddl = rdn.nextInt(0,13);
return newcarddl;
}//getcardDealer ende
public static Integer getcardPlayer(){
Random rdn = new Random();
int newcardpl = rdn.nextInt(0,13);
return newcardpl;
}//getcardPlayer ende

public static ArrayList<Integer> getcardvalureDealer (int Dnxcard){
    int[] carts = {11,2,3,4,5,6,7,8,9,10,10,10,10};
    ArrayList<Integer> Dealerlist = new ArrayList<Integer>();
    Dealerlist.add(carts[Dnxcard]);
    return Dealerlist;
}//getcardvalureDealer ende
public static ArrayList<Integer> getcardvalurePlayer (int Pnxcard){
    int[] carts = {11,2,3,4,5,6,7,8,9,10,10,10,10};
    ArrayList<Integer> Playerlist = new ArrayList<Integer>();
    Playerlist.add(carts[Pnxcard]);
    return Playerlist;
}//getcardvalurePlayer ende

public static Integer DealerscoreCal(ArrayList<Integer> Dealer) {
    int scoredealer = 0;
    for (int card : Dealer) {
        scoredealer += card;}
    return scoredealer;
}
public static Integer PlayerscoreCal(ArrayList<Integer> Player) {
    int scoreplayer = 0;
    for (int card : Player) {
        scoreplayer += card;}
    return scoreplayer;
}
}//blackjack ende

