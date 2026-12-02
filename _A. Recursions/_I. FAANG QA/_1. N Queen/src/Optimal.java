import java.util.ArrayList;
import java.util.List;

public class Optimal {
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

        boolean[] downD = new boolean[2*n-1], upD = new boolean[2*n-1], horiz = new boolean[n];
        fun(0, board, ans, n, downD, upD, horiz);
        System.out.println(ans);
    }

    public static void fun(int col, List<StringBuilder> board, List<List<String>> ans, int n,
                    boolean[] downD, boolean[] upD, boolean[] horiz){
        if(col == n){
            List<String> s = new ArrayList<>();

            for(StringBuilder b: board){
                s.add(b.toString());
            }
            ans.add(s);
            return;
        }

        for(int row =0; row<= n-1; row++){
            if(horiz[row] == false && downD[row+col] == false && upD[n-1+col-row] == false){
                // if no queen present in possible attacks.

                board.get(row).setCharAt(col, 'Q');
                horiz[row] = true;
                downD[row+col] = true;
                upD[n-1+col-row] = true;

                fun(col+1, board, ans, n, downD, upD, horiz);

                board.get(row).setCharAt(col, '.');
                horiz[row] = false;
                downD[row+col] = false;
                upD[n-1+col-row] = false;
            }
        }
    }
}