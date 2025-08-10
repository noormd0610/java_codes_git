
public class Interface {

    public static void main(String[] args) {
        //interface
        // Rook r = new Rook();
        // r.Moves();

//multiple inheritance(interface)
        Me m = new Me();
        m.Vegetables();
        m.Meat();
    }
}

//Total Abstraction (interface)

// interface ChessGame {
//     void Moves();
// }

// class Queen implements ChessGame {
//     public void Moves() {
//         System.out.println("Left , Right, Top , Bottom And Diaogonals(4 Directions)");
//     }
// }

// class Rook implements ChessGame {
//     public void Moves() {
//         System.out.println("Left , Right, Top, bottom ");
//     }
//     void Danger() {
//         System.out.println("DANGER");   // we can write extra func in a class
//     }
// }

// class King implements ChessGame {
//     public void Moves() {
//         System.out.println("left ,right, top, bottom, diagonal - 1 direction");
//     }
// }


//multiple inheritance(interface)
interface OnlyVegPerson {

    void Vegetables();
}

interface OnlyNonPerson {

    void Meat();
}

class Me implements OnlyVegPerson, OnlyNonPerson {

    public void Vegetables() {
        System.out.println(" I Eats Vegetables");
    }

    public void Meat() {
        System.out.println(" I Eats Meat");
    }
}
