/*
* Problem 1: Escape Room
*
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 *
 * Commands (type "help" in the game to see them):
 *   right/r, left/l, up/u, down/d       move one space         (+1 if the move works)
 *   jumpright/jump/jr, jumpleft/jl,
 *   jumpup/ju, jumpdown/jd              jump over one space    (+1 if the jump works)
 *   pickup/p                            pick up a prize        (+10, or -10 if no prize)
 *   spring/s                            spring a nearby trap   (+5, or -5 if no trap)
 *   replay                              show score and steps, then reset the board
 *   help/?                              list the commands      (score does not change)
 *   quit/q                              end the game
 * Any other command is invalid and costs 1 point.
 */
public class EscapeRoom
{
  public static void main(String[] args)
  {
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    System.out.println("Type \"help\" to see all the commands.\n");

    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move: one grid space is 60 pixels
    int m = 60;

    // running score for the whole game
    int score = 0;

    // set up game
    boolean play = true;
    while (play)
    {
      System.out.print("Enter a command > ");
      // static method call: read one line typed by the player
      String cmd = UserInput.getLine().trim().toLowerCase();

      // ---------- move one space ----------
      // movePlayer returns 0 if the move worked, or a negative penalty
      // for hitting a wall or going off the grid
      if (cmd.equals("right") || cmd.equals("r"))
      {
        int result = game.movePlayer(m, 0);
        score += result;
        if (result == 0)
        {
          score++;   // reward a successful move
        }
      }
      else if (cmd.equals("left") || cmd.equals("l"))
      {
        int result = game.movePlayer(-m, 0);
        score += result;
        if (result == 0)
        {
          score++;
        }
      }
      else if (cmd.equals("up") || cmd.equals("u"))
      {
        int result = game.movePlayer(0, -m);
        score += result;
        if (result == 0)
        {
          score++;
        }
      }
      else if (cmd.equals("down") || cmd.equals("d"))
      {
        int result = game.movePlayer(0, m);
        score += result;
        if (result == 0)
        {
          score++;
        }
      }

      // ---------- jump over one space (moves 2 spaces; walls still block) ----------
      else if (cmd.equals("jumpright") || cmd.equals("jump") || cmd.equals("jr"))
      {
        int result = game.movePlayer(2 * m, 0);
        score += result;
        if (result == 0)
        {
          score++;
        }
      }
      else if (cmd.equals("jumpleft") || cmd.equals("jl"))
      {
        int result = game.movePlayer(-2 * m, 0);
        score += result;
        if (result == 0)
        {
          score++;
        }
      }
      else if (cmd.equals("jumpup") || cmd.equals("ju"))
      {
        int result = game.movePlayer(0, -2 * m);
        score += result;
        if (result == 0)
        {
          score++;
        }
      }
      else if (cmd.equals("jumpdown") || cmd.equals("jd"))
      {
        int result = game.movePlayer(0, 2 * m);
        score += result;
        if (result == 0)
        {
          score++;
        }
      }

      // ---------- pick up a prize ----------
      // pickupPrize returns +10 for a prize, or -10 if there is no prize here
      else if (cmd.equals("pickup") || cmd.equals("p"))
      {
        score += game.pickupPrize();
      }

      // ---------- spring a trap ----------
      // check the player's own space and the 4 spaces around it with isTrap,
      // and spring the first trap found for +5
      else if (cmd.equals("spring") || cmd.equals("s"))
      {
        if (game.isTrap(0, 0))
        {
          score += game.springTrap(0, 0);
        }
        else if (game.isTrap(m, 0))
        {
          score += game.springTrap(m, 0);
        }
        else if (game.isTrap(-m, 0))
        {
          score += game.springTrap(-m, 0);
        }
        else if (game.isTrap(0, m))
        {
          score += game.springTrap(0, m);
        }
        else if (game.isTrap(0, -m))
        {
          score += game.springTrap(0, -m);
        }
        else
        {
          // no trap nearby: springTrap returns the -5 penalty
          score += game.springTrap(0, 0);
        }
      }

      // ---------- replay ----------
      // replay() resets the step count, so save the steps first.
      // replay() also gives +10 if the player reached the far right wall, -10 if not.
      else if (cmd.equals("replay"))
      {
        int steps = game.getSteps();
        score += game.replay();
        System.out.println("score=" + score);
        System.out.println("steps=" + steps);
        System.out.println("The board has been reset. Play again!");
        score = 0;
      }

      // ---------- help (does not change the score) ----------
      else if (cmd.equals("help") || cmd.equals("?"))
      {
        System.out.println("Commands:");
        System.out.println("  right/r, left/l, up/u, down/d   move one space");
        System.out.println("  jumpright/jump/jr, jumpleft/jl, jumpup/ju, jumpdown/jd   jump over one space");
        System.out.println("  pickup/p    pick up a prize");
        System.out.println("  spring/s    spring a trap next to you");
        System.out.println("  replay      show score and steps, then reset the board");
        System.out.println("  help/?      show this list");
        System.out.println("  quit/q      end the game");
      }

      // ---------- quit ----------
      else if (cmd.equals("quit") || cmd.equals("q"))
      {
        play = false;
      }

      // ---------- invalid command ----------
      else
      {
        System.out.println("\"" + cmd + "\" is not a valid command (-1 point). Type \"help\" for the list.");
        score--;
      }
    }

    // end of game: +10 if the player reached the far right wall, -10 if not
    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
