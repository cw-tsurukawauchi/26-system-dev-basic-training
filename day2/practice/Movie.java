public class Movie {
    String movieTitle;
    int availableSeats;
    int reservedSeats;

    // コンストラクタ（メソッド名にはクラス名を指定、戻り値の型を指定しない）
    Movie(String movieTitle, int availableSeats){
        // 引数の変数名とフィールドに定義されている変数名が同じ場合には、フィールドの変数名を呼び出す際に「this.」を付ける
        this.movieTitle = movieTitle;
        this.availableSeats = availableSeats;
        reservedSeats = 0;
    }

    void reserveSeats(int seats){
        if(availableSeats < seats){
            System.out.println(seats + "席予約しようとしましたが、空席が足りません。");
        } else if(availableSeats >= seats){
            availableSeats -= seats;
            reservedSeats += seats;
            System.out.println(seats + "席予約しました。");
            displaySeats();
        }
    }

    void cancelSeats(int seats){
        if(reservedSeats == 0){
            System.out.println("現在予約されている席はありません。");
            return;
        }
        if(seats > reservedSeats){
            System.out.println("キャンセルする席数が現在の予約席数（" + reservedSeats + "席）を超えています。");
            return;
        }
        if(seats <= reservedSeats){
            availableSeats += seats;
            reservedSeats -= seats;
            System.out.println(seats + "席キャンセルしました。");
            displaySeats();
            return;
        }
    }
    
    void displaySeats(){
        System.out.println("現在の予約席数: " + reservedSeats);
        System.out.println("現在の空席数: " + availableSeats);
    } 
}
