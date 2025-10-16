import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Snake {

    char[][] snakeBoard = null;
    Queue<Node> queue = new LinkedList<>();

    Snake(int row, int column){
        snakeBoard = new char[row][column];
        queue.add(new Node(0 , 0));
        this.snakeBoard[1][0] = 'X';
        this.snakeBoard[2][2] = 'X';
        this.snakeBoard[3][4] = 'X';
        this.snakeBoard[5][2] = 'X';
    }

    public void snakeMove(int row , int col){

        if(row >= 0 && row < snakeBoard.length && col >= 0 && col < snakeBoard[0].length){

            if(snakeBoard[row][col] == '.'){
                System.out.println("Invalid move");
                System.exit(0);
            }

            queue.add(new Node(row , col));

            if(snakeBoard[row][col] != 'X'){
                Node node = queue.poll();
                int r = node.getRow();
                int c = node.getColumn();
                snakeBoard[r][c] = '\0';
            }

            snakeBoard[row][col] = '.';

            if (!queue.isEmpty()){
                printSnake();
                System.out.println("Enter a Position (R,L,D,U) : ");
                Scanner sc = new Scanner(System.in);
                char direction = sc.next().charAt(0);

                if(direction == 'U'){
                    snakeMove(--row, col);
                }else if(direction == 'R'){
                    snakeMove(row , ++col);
                }else if(direction == 'L'){
                    snakeMove(row , --col);
                }else if(direction == 'D'){
                    snakeMove(++row, col);
                }


            }else{
                System.out.println("Invalid Move");
                System.exit(0);
            }

        }

    }

    public void printSnake(){

        for(char[] c : snakeBoard){
            for(int j = 0; j < snakeBoard[0].length; j++){
                System.out.print(c[j]+ " ");
            }
            System.out.println();
        }

    }

}
