/*
 * Jake Triester
 * Student ID: 2422151
 * triester@chapman.edu
 * CPSC 231 - 04
 * Assignment: MP3B - Spoons
 */

 //This file makes a class that makes a game of spoons


import java.util.ArrayList;
import java.util.LinkedList;
public class Game{
    public static int m_numPlayers;
    private Dealer m_dealer;
    //private int m_numSpoonsLeft;
    private ArrayList<Player> players;
    private Card c1;
    private LinkedList<Card> c;

    public Game(int n){
        m_numPlayers = n;
        m_dealer = new Dealer();
        //m_numSpoonsLeft = m_numPlayers - 1;
        c1 = new Card();
        c = new LinkedList<Card>();
        players = new ArrayList<Player>();
        for (int i = 1; i < m_numPlayers + 1; i++){
            Player p = new Player(i, m_dealer, m_numPlayers);
            players.add(p);
        }
    }

    public int getNumPlayers(){
        return m_numPlayers;
    }

    public Dealer getDealer(){
        return m_dealer;
    }

    // public int getNumSpoons(){
    //     return m_numSpoonsLeft;
    // }

    public void play(){
        while (true){
            for (int i = 0; i < m_numPlayers; i++){
                if (i == (m_numPlayers)){
                    i = 0;
                }
                if ((i == 0) && (m_dealer.size() != 0)){
                    c = m_dealer.deals(1);
                    c1 = c.get(0);
                    System.out.println("Player " + (i+1) + "'s turn");
                    c1 = players.get(0).takeTurn(c1, m_numPlayers);
                }
                else{
                    System.out.println("Player " + (i+1) + "'s turn");
                    c1 = players.get(i).takeTurn(c1, m_numPlayers);
                }
                //System.out.println(players.get(i).getNumSpoons());
                if (players.get(0).getNumSpoons() == 0){
                    break;
                }
            }
            if (players.get(0).getNumSpoons() == 0){
                break;
            }
        }
        for (int i = 0; i < m_numPlayers; i++){
            if (players.get(i).getHasSpoon() == false){
                System.out.println("Player " + (i+1) + " has lost the game");
            }
        }
    }
}