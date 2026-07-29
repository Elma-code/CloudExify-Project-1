To: CloudExify Summer Internship 2026.
From: CX-INT-2026-JAVA-0100.
Date: July 29,2026.
Subject: Number Guessing Game
Introduction: 
  A no. guessing game built with Java-Swing, featuring difficulty modes, top scores, and a leader board, all of which are saved to disk 
  between sessions
Main Options:
Difficulty Choice (easy and hard)
Other Options: 
  Guess(triggered on enter)
  New Game 
  Replay 
  Play Again?
  Exiting options
Features and Functions: 
  Two Difficulty Modes: 
    Easy: Guessing no. range= 1-50
    Hard: Guessing no. range= 1-200
  Ten attempts per round 
  hints shown as Too High and Too Low
  Already Guessed message displayed in case of repeated guess
  Select within range message displayed when an out of range no. is guessed
  Invalid input message displayed incase player attempts to enter anything other than a no.
  Persistent best score per difficulty(bestscore_EASY.txt and bestscore_HARD.txt) stored to a local file and reloaded on startup
  Top-5 best scores leader board, per difficulty (leaderboard_EASY.txt and leaderboard_HARD.txt)saved to disk and updated automatically
  Replay and New Game options: Replay just refreshes the current selected difficulty by generating a new no. and turning the attempt count
    back to zero, while New Game restarts the whole game taking the player back to Choose Difficulty/Mode
  A Graphical Progress bar(tracks the attempts)
  Game Over Window:
    displaying the congradulatory message or out of attempts message revealing the secret no., the top scores (updated),  and a 
    Play Again? option: 
      if selected yes a new game is started
      if selected no a goodbye message shown, if the player wishes to exit the game, ok button available, however in case of a change of 
      mind the player may select cancel and play again
How to Run:
  javac Game.java
  java Game
  No external dependencies — pure Java (Swing + standard library).
Project Structure:
  Classes and their	Responsibilities:
    ScoreRepository:	Handles loading/saving best scores and leaderboards to text files
    Guess:	Core game logic — generating the secret number, validating guesses, tracking attempts
    GameFrame:	Swing GUI — menu screen, gameplay screen, and game-over dialog
    Game:	Entry point (main)
  The project follows a light separation of concerns:
    game logic and persistence are decoupled from the GUI, so the core game (Guess + ScoreRepository) 
    could be reused with a different front end (e.g., a console version) with minimal changes.
Design Notes(What I learned):
  Wrapping Text in <html> and using <br> instead of \n, as JLabel displays \n as a stray character and not as a line break by default
  Different if else syntax,(condition)?"if true": "if false". e.g: int m=(a==4)? "correct" : "wrong";
  Use of Runnable Lambdas (showPlayScreen, showMenu), thus preventing repetition and mistakes 



<img width="401" height="301" alt="Game Start" src="https://github.com/user-attachments/assets/9937e2f4-0d6b-47ee-b13a-b066ea4eb7ba" />
<img width="402" height="302" alt="easy mode" src="https://github.com/user-attachments/assets/a8fa3348-85db-4255-b4aa-07edaa5ad92f" />
<img width="399" height="298" alt="hint easy mode" src="https://github.com/user-attachments/assets/325237ea-6b68-4cc8-a07a-e65a6bc2c4f5" />

<img width="400" height="300" alt="out of range no" src="https://github.com/user-attachments/assets/41fdaac7-b9e1-45e2-a95d-0b3e1a74e3be" />
<img width="399" height="300" alt="Out of Range Message Displayed" src="https://github.com/user-attachments/assets/5e3fb879-dc59-4957-89ae-1066d1406606" />
<img width="399" height="300" alt="repeated guess easy mode" src="https://github.com/user-attachments/assets/009e08ca-7aec-4c38-bc60-f9d34d5b4cd6" />

<img width="399" height="299" alt="corrrect guess easy mode" src="https://github.com/user-attachments/assets/f96d5a99-5bec-4c32-ac39-f9737eb7d658" />


<img width="280" height="196" alt="game over easy mode" src="https://github.com/user-attachments/assets/d53175c4-244b-45b6-9c1b-019f0710d34c" />
<img width="398" height="297" alt="selecting yes after wining round(main screen updated) easy mode" src="https://github.com/user-attachments/assets/05a1f059-2ffa-4662-b142-2699b78235f1" />
<img width="404" height="300" alt="second correct EM" src="https://github.com/user-attachments/assets/880c539f-cba6-4462-a33e-ca2f9929a1a7" />
<img width="277" height="206" alt="second game over easy mode" src="https://github.com/user-attachments/assets/d1f6dcd5-3ce5-4529-98ab-39e253b7e84b" />

<img width="401" height="299" alt="easy mode updated" src="https://github.com/user-attachments/assets/458370dc-f6e1-4d9a-8240-668e913d773e" />



<img width="398" height="299" alt="validity message EM" src="https://github.com/user-attachments/assets/2309e7d6-d19c-45e5-b08a-0070eb1b2ded" />
<img width="397" height="297" alt="validity message EM (2)" src="https://github.com/user-attachments/assets/a5dd187f-9f0f-4ae0-88b1-c0d3751834d2" />

<img width="404" height="300" alt="second correct EM" src="https://github.com/user-attachments/assets/9842a9e9-dc2a-4667-b8fd-938cfae534ec" />
<img width="277" height="206" alt="second win game over easy mode" src="https://github.com/user-attachments/assets/c95153d3-b1da-480e-aa10-8bb745f99b78" />
<img width="278" height="207" alt="out of attempts easy mode" src="https://github.com/user-attachments/assets/94db06d6-e1ad-4c0f-b277-b71625bca877" />

<img width="402" height="301" alt="hard mode" src="https://github.com/user-attachments/assets/9202baf2-ddf0-423f-9f93-d98ca63bdd38" />


<img width="400" height="299" alt="hard mode guess" src="https://github.com/user-attachments/assets/9d08f13d-8f67-4894-9b09-f84d0e1b086f" />
<img width="402" height="303" alt="hard mode hint" src="https://github.com/user-attachments/assets/4b5d102a-7a0b-45ba-8cb4-17186af95f23" />

<img width="399" height="299" alt="repeated guess hard mode" src="https://github.com/user-attachments/assets/c48dbbff-fd3d-4ee8-9c86-a2469d99a37e" />

<img width="398" height="296" alt="out of range attempt HM" src="https://github.com/user-attachments/assets/0e983666-9660-460a-8078-5d7c5dc6972a" />
<img width="399" height="299" alt="out of range message HM" src="https://github.com/user-attachments/assets/42585d69-8edf-4ca9-b4c2-44674e7936fb" />

<img width="277" height="175" alt="out of attempts hard mode" src="https://github.com/user-attachments/assets/42eec0d9-daa1-4512-a76a-d6ecf0124d7e" />


<img width="402" height="297" alt="correct attempt HM" src="https://github.com/user-attachments/assets/83e3e4d9-a811-4363-9070-3d65dcdcd10d" />
<img width="403" height="297" alt="game  over hard mode" src="https://github.com/user-attachments/assets/40fdb337-19b1-42fc-8f19-637c64eff081" />
<img width="401" height="301" alt="selecting yes after wining round(main screen updated) hard mode" src="https://github.com/user-attachments/assets/962a36bf-62c9-4ac6-b66d-2b6af1a8e95a" />


<img width="399" height="299" alt="INVALID INPUT ATTEMT" src="https://github.com/user-attachments/assets/19610bbe-6428-478a-8c52-6f09ec0061a4" />


<img width="402" height="301" alt="out of attempts message" src="https://github.com/user-attachments/assets/f45fa39e-b279-4353-a76e-5fda090f91b6" />




<img width="517" height="129" alt="Goodbi message" src="https://github.com/user-attachments/assets/6909e65a-20ca-4f17-b4fb-ee7ba6e29da7" />
<img width="400" height="298" alt="selecting cancel at goodbi" src="https://github.com/user-attachments/assets/66dcc734-9f52-4d99-bd5c-4ac18f826be5" />
