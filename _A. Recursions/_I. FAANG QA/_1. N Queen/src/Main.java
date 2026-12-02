import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int n =4;

        List<List<String>> ans = new ArrayList<>();  // List<List<String>> is expected return
        List<StringBuilder> board = new ArrayList<>();
        // but StringBuilder is best way to modify string as compare to string
        // so we will store board with StringBuilder then convert it in string while putting board in ans.

        for(int i=0; i<= n-1; i++){ // for each row
            StringBuilder s  = new StringBuilder();

            for(int j=0; j<= n-1; j++){
                s.append('.');
            }
            board.add(s);

        }

        System.out.println(board);   // ["....",   "....",  "....",   "...."]
        fun(0, board, ans, n);
        System.out.println(ans);
    }

    public static void fun(int col, List<StringBuilder> board, List<List<String>> ans, int n){
        if(col == n){
            List<String> s = new ArrayList<>();

            for(StringBuilder b: board){
                s.add(b.toString());
            }
            ans.add(s);
            return;
        }

        for(int row =0; row<= n-1; row++){
            if(placementPossible(row, col, n, board) == true){
                board.get(row).setCharAt(col, 'Q');

                fun(col+1, board, ans, n);

                board.get(row).setCharAt(col, '.');
            }
        }
    }

    public static boolean placementPossible(int row, int col, int n, List<StringBuilder> board){
        int origRow = row;
        int origCol = col;

        while(row >= 0 && col >= 0){
            if(board.get(row).charAt(col) == 'Q'){
                return false;
            }
            row--;
            col--;
        }

        row = origRow;
        col = origCol;
        while(row <= n-1 && col >= 0){
            if(board.get(row).charAt(col) == 'Q'){
                return false;
            }
            row++;
            col--;
        }

        row = origRow;
        col = origCol;
        while(col >= 0){
            if(board.get(row).charAt(col) == 'Q'){
                return false;
            }
            col--;
        }

        return true;
    }
}