# Tic-Tac-Toe

Tic-tac-toe in the terminal, written in Java, against a computer you can't beat. I made it for my siblings, and it started a series of four games.

```
X|O|X
-+ +-
 |O| 
-+ +-
 |O|X
The A.I wins
```

## Play it

You need Java 14 or newer. From the project folder:

```
java Tic_Tac_Toe/src/Main.java
```

You are X and go first. Type a number from 1 to 9 to pick a square:

```
1 2 3
4 5 6
7 8 9
```

## How it works

The computer uses the **minimax** algorithm. For every free square, it plays out all the ways the game could end, assuming you also play your best, and picks the square with the best result. It prefers quick wins and slow losses. Tic-tac-toe is small enough to check completely, so the best you can get is a draw.

My first version picked random squares. I added minimax afterwards, just for fun.

Everything is in one file, `Tic_Tac_Toe/src/Main.java`. The game expects a number from 1 to 9 and doesn't check for other input yet.

## The next versions

1. **This one:** tic-tac-toe in the terminal (Java)
2. [Tic-tac-toe in the browser](https://github.com/EC1819/Web-Version-of-Tic-Tac-Toe) (JavaScript)
3. [Ultimate in the terminal](https://github.com/EC1819/Ultimate-Tic-Tac-Toe) (Java)
4. [Ultimate in the browser](https://github.com/EC1819/web-ultimate-tic-tac-toe) (JavaScript), which you can [play online](https://ec1819.github.io/web-ultimate-tic-tac-toe/)
