/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.game;

import java.util.Scanner;
import java.util.Random;
import java.io.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
//File Handling
class ScoreRepository{
    static final int EASY = 1;
    static final int HARD = 2;
    private static final String EASYSCR_FILE="bestscore_EASY.txt";
    private static final String HARDSCR_FILE="bestscore_HARD.txt";
    private static final String Leaderboard_EASY_FILE="leaderboard_EASY.txt";
    private static final String Leaderboard_HARD_FILE="leaderboard_HARD.txt";
    
    private int bestScoreEASY;
    private int bestScoreHARD;
    private List<Integer> leaderboardEASY;
    private List<Integer> leaderboardHARD;
    public ScoreRepository(){
        bestScoreEASY=loadbestscore(EASYSCR_FILE);
        bestScoreHARD=loadbestscore(HARDSCR_FILE);
        leaderboardEASY=loadleaderboard(Leaderboard_EASY_FILE);
        leaderboardHARD=loadleaderboard(Leaderboard_HARD_FILE);
    }
    private String Scorefile(int d){
        return d==EASY? EASYSCR_FILE :HARDSCR_FILE;
    }
    private String Leaderboardfile (int d){
        return d==EASY ? Leaderboard_EASY_FILE: Leaderboard_HARD_FILE;
    }
    public int getbestscore(int d){
        return d==EASY ?bestScoreEASY: bestScoreHARD;
    }
    private List<Integer> getLeaderboard(int d){
        return d== EASY ? leaderboardEASY: leaderboardHARD;
    }
    private int loadbestscore(String filename){
        try{
            BufferedReader reader=new BufferedReader(new FileReader(filename));
            String line=reader.readLine();
            reader.close();
            if (line!=null){
                return Integer.parseInt(line);
            }
        }catch(IOException e){
            System.out.println(e);
        }
        return Integer.MAX_VALUE;
    }
    private void savebestscore(String filename, int score){
        try {
            BufferedWriter writer=new BufferedWriter(new FileWriter(filename));
            writer.write(String.valueOf(score));
            writer.close();
        } catch (IOException e){
            System.out.println("error saving score"+e.getMessage());
        }
    }
    public void updateBestScore(int d , int a){
        int current=getbestscore(d);
        if (a < current){
            if(d== EASY){
                bestScoreEASY=a;
            }else{
                bestScoreHARD=a;
            }
        savebestscore(Scorefile(d),a);
        }
    }
    private List<Integer> loadleaderboard(String filename){
    List<Integer> topScore= new ArrayList<>();
        try{
            BufferedReader reader= new BufferedReader(new FileReader(filename));
            String r= reader.readLine();
            while (r!=null){
                topScore.add(Integer.parseInt(r));
                r=reader.readLine();
            }
            reader.close();
        }catch(IOException e){
            System.out.println("Leader Board: Starting Fresh! ");
        }
        return topScore;
    }
    public void updateleaderBoard(int d, int newScore){
        List<Integer> targetlist= getLeaderboard(d);       
        if (targetlist.contains(newScore)) return;  
            targetlist.add(newScore);
            Collections.sort(targetlist);
            if (targetlist.size()>5){
                targetlist= new ArrayList<>(targetlist.subList(0, 5));
                if (d==EASY){
                    leaderboardEASY= targetlist;
                    }else{
                    leaderboardHARD= targetlist;
                    }
                }
            
            try{
                BufferedWriter writer=new BufferedWriter(new FileWriter(Leaderboardfile((d))));
                for(int Score: targetlist){
                   writer.write(Score+"\n");           
                }
                writer.close();
            }catch(IOException e){
                System.out.println("Error Saving best score!");
           }
        }
        public String displayleaderboard(int d){
        List <Integer> active=getLeaderboard(d); 
        StringBuilder sb =new StringBuilder("Top Scores: \n");
        if (active.isEmpty()){
            sb.append("No Scores Yet");
        }else{
        for(int i=0; i<active.size();i++){
            sb.append((i+1)).append(". ").append(active.get(i)).append(" attempts\n");
            }
        }
        return sb.toString();
    }
}
//Core Logic
class Guess{
    private final ScoreRepository scores;
    private final Random random=new Random();
    private int secretNumber;
    private int attempts;
    private int currentDifficulty;
    private int currentrange;
    private Set<Integer> guesseD= new HashSet<>();
    
    public Guess(ScoreRepository s){
        scores=s;
    }
    public void startNewGame(int d){
        currentDifficulty= d;
    if (d==1){
        currentrange=50;
    }else{
        currentrange=200;
    }
    secretNumber= random.nextInt(currentrange)+1;
    attempts=0;
    guesseD.clear();
}
    public int getcurrentDifficulty(){
        return currentDifficulty;
    }
    public int getattempts(){
        return attempts;
    }
    public String makeGuess(int guess){
    if (guess<1 || guess>currentrange){
        return " Please guess between 1 and "+currentrange+"! ";
    }
    if (guesseD.contains(guess)){
        String hint = (guess< secretNumber)? "Too Low!": "Too High!";
        return " Already guessed "+guess+"! Try a different no. "+"\nHint: "+hint;
    }
    guesseD.add(guess);
    attempts++;
    if (guess==secretNumber){
        scores.updateleaderBoard(currentDifficulty, attempts);
        scores.updateBestScore(currentDifficulty, attempts);
        return "CORRECT!! \n Total Attempts Taken: "+attempts;
    } else if (attempts>=10){
        return "Out of Attempts! \n Secret Number: "+secretNumber;
    } else if (guess < secretNumber){
        return "\n Hint: Too Low!";
    } else {
        return "\n Hint: Too High!";
    }
}
}
//GUI
class GameFrame extends JFrame{
    private final ScoreRepository scores=new ScoreRepository();
    private final Guess game= new Guess(scores);
    private boolean gameStarted=false;
    private String BestScoreText(int d){
        int best=scores.getbestscore(d);
        String label=(d==ScoreRepository.EASY)? "EASY" : "HARD";
        return "Best Score ("+label+" Mode):"+(best==Integer.MAX_VALUE? "none yet": best+" attempts");
    }
    private String asHtml(String text){
        return "<html>"+text.replace("\n", "<br>")+ "</html>";
    }
    public GameFrame(){
        super("CLOUDEXIFY GUESS GAME");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        JLabel titlelabel=new JLabel(" Game Mode ", SwingConstants.CENTER);
        add(titlelabel, BorderLayout.NORTH);
        
        JPanel panel= new JPanel(new FlowLayout());
        add(panel, BorderLayout.CENTER);
        
        JLabel attemptlabel=new JLabel("Attempts 0/10");
        attemptlabel.setPreferredSize(new Dimension(120, 20));

        JLabel bestScorelabelE=new JLabel(BestScoreText(ScoreRepository.EASY));
        JLabel bestScorelabelH=new JLabel(BestScoreText(ScoreRepository.HARD));
        JPanel bestScrpanel=new JPanel();
        bestScrpanel.setLayout(new BoxLayout(bestScrpanel, BoxLayout.Y_AXIS));
        bestScrpanel.add(bestScorelabelE);
        bestScrpanel.add(bestScorelabelH);
    JButton easy= new JButton("Easy(Range: 1-50)");
    JButton hard= new JButton ("Hard (Range: 1-200)");
    JTextField guessField= new JTextField(10);
    
        JButton replayButton= new JButton("Replay");
    
    JButton guessButton= new JButton("Guess!");
    JButton newGame = new JButton("New Game");
    
    JProgressBar gpb= new JProgressBar(0,10);
    gpb.setValue(0);
    gpb.setStringPainted(true);
    gpb.setPreferredSize(new Dimension(150,20));
    
    JLabel label=new JLabel("");
    label.setPreferredSize(new Dimension(350, 40));
    JTextArea leaderboardarea= new JTextArea("Leader Board: (no score yet)", 6, 20);
    leaderboardarea.setEditable(false);
    panel.add(easy);
    panel.add(hard);
    panel.add(guessField);
    panel.add(guessButton);
    
    panel.add(replayButton);
    
    panel.add(newGame);
    panel.add(label);
    panel.add(leaderboardarea);
    panel.add(bestScrpanel);
    panel.add(attemptlabel);
    panel.add(gpb);
    
    guessField.setVisible(false);
    guessButton.setVisible(false);
    
    replayButton.setVisible(false);
    
    newGame.setVisible(false);
    label.setVisible(false);
    leaderboardarea.setVisible(false);
    
    bestScrpanel.setVisible(true);
    
    attemptlabel.setVisible(false);
    gpb.setVisible(false);
    
    Runnable Showplayscreen=()->{
        easy.setVisible(false);
        hard.setVisible(false);
        guessField.setVisible(true);
        guessButton.setVisible(true);
        
        replayButton.setVisible(true);
        
        newGame.setVisible(true);
        label.setVisible(true);
        leaderboardarea.setVisible(true);
        bestScrpanel.setVisible(false);
        attemptlabel.setVisible(true);
        attemptlabel.setText("Attempts: 0/10");
        gpb.setVisible(true);
        gpb.setValue(0);
        panel.revalidate();
        panel.repaint();
    };
    Runnable ShowMenu=()->{
        easy.setVisible(true);
        hard.setVisible(true);
        guessField.setVisible(false);
        guessButton.setVisible(false);
        replayButton.setVisible(false);
        newGame.setVisible(false);
        label.setVisible(false);
        leaderboardarea.setVisible(false);
        bestScrpanel.setVisible(true);
        attemptlabel.setVisible(false);
        gpb.setVisible(false);
        guessField.setText("");
        label.setText("");  
        panel.revalidate();
        panel.repaint();
    };
    easy.addActionListener(e-> {
        game.startNewGame(ScoreRepository.EASY);
        gameStarted = true;
        guessButton.setEnabled(true);
        titlelabel.setText("Easy Mode! Range: 1-50");
        leaderboardarea.setText(scores.displayleaderboard(ScoreRepository.EASY));
        Showplayscreen.run();
        
    });
    hard.addActionListener(e-> {
        game.startNewGame(ScoreRepository.HARD);
        gameStarted = true;
        guessButton.setEnabled(true);
        titlelabel.setText("Hard Mode! Range: 1-200");
        leaderboardarea.setText(scores.displayleaderboard(ScoreRepository.HARD));
        Showplayscreen.run();
    });
    guessButton.addActionListener(e -> {
        if(!gameStarted){
            label.setText(" pls choose difficulty first! ");
            return;
        }
        int guess;
        try{
            guess = Integer.parseInt(guessField.getText());
        }catch(NumberFormatException ex){
            label.setText("Please Enter a Valid Number! ");
            return;
        }
        String result = game.makeGuess(guess);
        label.setText(asHtml(result));
        guessField.setText("");
        attemptlabel.setText("Attempts: "+game.getattempts()+"/10");
        gpb.setValue(game.getattempts());
            if (result.startsWith("CORRECT") || result.startsWith("Out of Attempts")){
                gameStarted=false;
                guessButton.setEnabled(false);
                int Difficulty=game.getcurrentDifficulty();
                if (result.startsWith("CORRECT")) {
                   leaderboardarea.setText(scores.displayleaderboard(Difficulty));
                    
                if (Difficulty==ScoreRepository.EASY){
                        bestScorelabelE.setText(BestScoreText(ScoreRepository.EASY));
                    }else{
                        bestScorelabelH.setText(BestScoreText(ScoreRepository.HARD));
                    }
            }
                String html=(result+"\n"+ scores.displayleaderboard(Difficulty)+"\n Play Again? ").replace("\n", "<br>");
                String message= "<html><center>" +html +"</center></html>";
                int choice=JOptionPane.showConfirmDialog(this, message,"Game Over",JOptionPane.YES_NO_OPTION);
                if  (choice==JOptionPane.YES_OPTION){
                    titlelabel.setText("Choose Difficulty");
                    ShowMenu.run();
                }else{
                    int goodbiChoice=JOptionPane.showConfirmDialog(this, "Goodbye! Thanks for Playing CloudExify Guess Game. Select OK to Exit Game ", "Guess Game", JOptionPane.OK_CANCEL_OPTION);
                    if (goodbiChoice==JOptionPane.CANCEL_OPTION){
                        titlelabel.setText("Choose Difficulty");
                        ShowMenu.run();
                    }else{
                        dispose();
                    }
                }
            }
        });
    replayButton.addActionListener(e->{
        int d= game.getcurrentDifficulty();
        game.startNewGame(d);
        gameStarted=true;
        guessButton.setEnabled(true);
        leaderboardarea.setText(scores.displayleaderboard(d));
        attemptlabel.setText("Attempts: 0/10");
        gpb.setValue(0);
        guessField.setText("");
        label.setText("");
    });
    guessField.addActionListener(e-> guessButton.doClick());
    newGame.addActionListener(e->{
        gameStarted=false;
        label.setText(" New Game! Choose game mode");
        guessField.setText("");
        label.setText("");
        ShowMenu.run();
    });
    setVisible(true);
    }
}
//Entry Point
public class Game {
    public static void main(String[] args) {
        GameFrame G = new GameFrame();
    }
}
